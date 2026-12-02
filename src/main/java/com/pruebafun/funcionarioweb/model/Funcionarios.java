package com.pruebafun.funcionarioweb.model;

import jakarta.persistence.*;

@Entity
@Table(name="funcionarios")
public class Funcionarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_funcionario;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "correo", nullable = false)
    private String correo;
    @Column(name = "puesto", nullable = false)
    private String puesto;
    @Column(name = "salario", nullable = false)
    private double salario;
    @ManyToOne
    @JoinColumn(name="id_departamento", nullable = false)
    private Departamentos departamento;

    public Funcionarios() {
    }

    public Funcionarios(String nombre, String correo, String puesto, double salario, Departamentos departamento) {
        this.nombre = nombre;
        this.correo = correo;
        this.puesto = puesto;
        this.salario = salario;
        this.departamento = departamento;
    }

    public Long getId_funcionario() {
        return id_funcionario;
    }

    public void setId_funcionario(Long id_funcionario) {
        this.id_funcionario = id_funcionario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public Departamentos getDepartamentos() {
        return departamento;
    }
    public void setDepartamentos(Departamentos departamentos) {
        this.departamento = departamento;
    }

}
