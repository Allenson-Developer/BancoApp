/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.bancoapp;

public class Ahorro extends Cuenta {
    
    private String fechaCreacion;
    
    public Ahorro(){
        
    }
    public Ahorro (String numeroCuenta, long dniCliente, double SaldoActual, String fechaCreacion){
        super(numeroCuenta, dniCliente, SaldoActual);
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    @Override
    public String toString(){
        return "Ahorro{"+
        "numeroCuenta='" + getNumeroCuenta() + '\'' +
        ", dniCliente=" + getDniCliente() +
        ", SaldoActual=" + getSaldoActual()+
        "fechaCreacion='" + getFechaCreacion() + '\'' +
        '}';        
        
    } 
    
}
