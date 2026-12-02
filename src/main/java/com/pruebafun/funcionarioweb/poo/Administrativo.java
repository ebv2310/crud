package com.pruebafun.funcionarioweb.poo;

public class Administrativo extends Funcionario {
    public Administrativo(){}
    public Administrativo(String nombre, String correo, String puesto, double salario){
        super(nombre, correo, puesto, salario);
    }
    @Override
    public double calcularBono(){return super.calcularBono(5);}
}
