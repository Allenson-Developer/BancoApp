/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.banco.bancoapp;

public class Cuenta {
    
   private String numeroCuenta;
   private long dniCliente;
   private double SaldoActual;
   
   public Cuenta(){    
       
   }
   public Cuenta( String numeroCuenta, long dniCliente, double SaldoActual){
       this.numeroCuenta = numeroCuenta;
       this.dniCliente = dniCliente;
       this.SaldoActual = SaldoActual;
   }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public long getDniCliente() {
        return dniCliente;
    }

    public void setDniCliente(long dniCliente) {
        this.dniCliente = dniCliente;
    }

    public double getSaldoActual() {
        return SaldoActual;
    }

    public void setSaldoActual(double SaldoActual) {
        this.SaldoActual = SaldoActual;
    }
    }
