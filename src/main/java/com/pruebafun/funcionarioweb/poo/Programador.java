package com.pruebafun.funcionarioweb.poo;

public class Programador extends Funcionario{
    public Programador(){}
    public Programador(String nombre, String correo, String puesto, double salario){
        super(nombre, correo, puesto, salario);
    }
    @Override
    public double calcularBono(){return super.calcularBono(15);}

}
