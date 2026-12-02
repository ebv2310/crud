package com.pruebafun.funcionarioweb.poo;

public class Analista extends Funcionario{
    public Analista(){}
    public Analista(String nombre, String correo, String puesto, double salario){
        super(nombre, correo, puesto, salario);
    }
    @Override
    public double calcularBono(){return super.calcularBono(10);}
}
