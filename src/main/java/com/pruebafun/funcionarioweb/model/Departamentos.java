package com.pruebafun.funcionarioweb.model;

import jakarta.persistence.*;

@Entity
@Table(name="departamentos")
public class Departamentos {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id_departamento;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name="descripcion")
    private String descripcion;

    public Departamentos() {
    }
    public Departamentos(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    public Long getId_departamento() {
        return id_departamento;
    }
    public void setId_departamento(Long id_departamento) {
        this.id_departamento = id_departamento;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
