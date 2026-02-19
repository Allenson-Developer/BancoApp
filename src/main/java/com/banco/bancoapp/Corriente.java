/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.bancoapp;

public class Corriente extends Cuenta {
    
    private double impuesto;    
    
    public Corriente(){
        
    }
    public Corriente(String numeroCuenta, long dniCliente, double SaldoActual, double impuesto){
        super(numeroCuenta, dniCliente, SaldoActual);
        this.impuesto = impuesto;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }
    @Override
    public String toString(){
        return "Ahorro{"+
        "numeroCuenta='" + getNumeroCuenta() + '\'' +
        ", dniCliente=" + getDniCliente() +
        ", SaldoActual=" + getSaldoActual()+
        "impuesto='" + getImpuesto() + '\'' +
        '}';        
    }
}
