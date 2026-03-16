package com.evidencia2.iac.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class RegistroIAC {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private int edad;
    private String sexo;
    private double estatura; // metros
    private double cadera; // cm
    private double iac; // Resultado calculado
    private Date fechaRegistro;

    public RegistroIAC() {
        this.fechaRegistro = new Date();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    
    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }
    
    public double getCadera() { return cadera; }
    public void setCadera(double cadera) { this.cadera = cadera; }
    
    public double getIac() { return iac; }
    public void setIac(double iac) { this.iac = iac; }
    
    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    
    public void calcularIAC() {
        if (estatura > 0) {
            // Fórmula: IAC = (Cadera (cm) / Estatura (m)^1.5) - 18
            this.iac = (cadera / Math.pow(estatura, 1.5)) - 18;
        }
    }
}
