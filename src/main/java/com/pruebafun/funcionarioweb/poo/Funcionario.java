package com.pruebafun.funcionarioweb.poo;

public abstract class Funcionario implements Remunerable{

    private Long id_funcionario;
    private String nombre;
    private String correo;
    private String puesto;
    private double salario;

    public Funcionario() {
    }

    public Funcionario(String nombre, String correo, String puesto, double salario) {
        this.nombre = nombre;
        this.correo = correo;
        this.puesto = puesto;
        this.salario = salario;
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

    public abstract double calcularBono();
    public double calcularBono(double porcentaje){return salario*(porcentaje/100);}
    @Override
    public double calcularSalarioTotal() {return salario + calcularBono();}
}
