package com.evidencia2.iac.controller;

import com.evidencia2.iac.model.RegistroIAC;
import com.evidencia2.iac.service.IACService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/iac")
public class IACController {

    @Autowired
    private IACService service;

    @GetMapping
    public List<RegistroIAC> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<RegistroIAC> crear(@RequestBody RegistroIAC registro) {
        return ResponseEntity.ok(service.guardar(registro));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistroIAC> obtener(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegistroIAC> actualizar(@PathVariable Long id, @RequestBody RegistroIAC registro) {
        return service.actualizar(id, registro)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok().build();
    }
}
