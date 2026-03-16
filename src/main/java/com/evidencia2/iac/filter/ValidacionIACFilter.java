package com.evidencia2.iac.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class ValidacionIACFilter implements Filter {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Validación y Procesamiento para POST (Creación)
        if ("POST".equalsIgnoreCase(req.getMethod()) && req.getRequestURI().contains("/api/iac")) {
            
            // 1. Validar Content-Type
            String contentType = req.getContentType();
            if (contentType == null || !contentType.contains("application/json")) {
                res.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE, "El contenido debe ser application/json");
                return;
            }

            // 2. Envolver request para leer body
            CachedBodyHttpServletRequest wrappedRequest = new CachedBodyHttpServletRequest(req);
            
            try {
                // 3. Leer y Validar JSON
                JsonNode rootNode = objectMapper.readTree(wrappedRequest.getReader());
                
                if (rootNode.has("estatura") && rootNode.has("cadera")) {
                    double estatura = rootNode.get("estatura").asDouble();
                    double cadera = rootNode.get("cadera").asDouble();

                    // Reglas de Negocio (Validación de Rangos)
                    if (estatura < 0.5 || estatura > 2.5) {
                        res.sendError(HttpServletResponse.SC_BAD_REQUEST, "La estatura debe estar entre 0.5m y 2.5m");
                        return;
                    }
                    if (cadera < 40 || cadera > 200) {
                        res.sendError(HttpServletResponse.SC_BAD_REQUEST, "La cadera debe estar entre 40cm y 200cm");
                        return;
                    }
                } else {
                    res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Faltan campos requeridos (estatura, cadera)");
                    return;
                }
            } catch (Exception e) {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST, "JSON malformado o inválido");
                return;
            }

            // Logging de auditoría
            System.out.println("[FILTRO IAC] Petición válida procesada: " + req.getMethod());
            
            // Pasar el request envuelto para que el Controller pueda leerlo de nuevo
            chain.doFilter(wrappedRequest, response);
            return;
        }

        // Logging de auditoría general
        System.out.println("[FILTRO IAC] Procesando petición: " + req.getMethod() + " " + req.getRequestURI());

        // Continuar con la cadena normal
        chain.doFilter(request, response);
    }
}
