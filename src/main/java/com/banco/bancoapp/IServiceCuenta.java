/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.bancoapp;

import java.util.List;
public interface IServiceCuenta {
    
    void crearCuenta(Cuenta cuenta);
    
    Cuenta obtenerCuenta ( String numeroCuenta);
    
    List<Cuenta> listarCuentas();
    
}
