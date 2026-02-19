package com.banco.bancoapp;

import java.util.Scanner;

public class BancoApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ServiceCuenta service = new ServiceCuenta();
        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Listar cuentas Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener cuenta por numero");
            System.out.println("6. Salir");
           

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    for (Cuenta c : service.listarCuentas()) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 2:
                    for (Cuenta c : service.listarCuentas()) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Numero cuenta:");
                    String numA = sc.nextLine();

                    System.out.println("DNI:");
                    long dniA = sc.nextLong();

                    System.out.println("Saldo:");
                    double saldoA = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Fecha Creacion:");
                    String fecha = sc.nextLine();

                    service.crearCuenta(new Ahorro(numA, dniA, saldoA, fecha));
                    break;

                case 4:
                    System.out.println("Numero cuenta:");
                    String numC = sc.nextLine();

                    System.out.println("DNI:");
                    long dniC = sc.nextLong();

                    System.out.println("Saldo:");
                    double saldoC = sc.nextDouble();

                    System.out.println("Impuesto:");
                    double impuesto = sc.nextDouble();
                    sc.nextLine();

                    service.crearCuenta(new Corriente(numC, dniC, saldoC, impuesto));
                    break;

                case 5:
                    System.out.println("Numero cuenta:");
                    String buscar = sc.nextLine();

                    Cuenta cuenta = service.obtenerCuenta(buscar);

                    if (cuenta != null) {
                        System.out.println(cuenta);
                    } else {
                        System.out.println("Cuenta no encontrada");
                    }
                    break;
            }

        } while (opcion != 6);
    }
}
