package app;

import java.util.Scanner;
import model.*;

public class Main {

    private static Banco banco = new Banco("Armenia", "123456789", "Banco UQ");
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n=== MENU BANCO ===");
            System.out.println("1. Crear cuenta Ahorros");
            System.out.println("2. Crear cuenta Corriente");
            System.out.println("3. Crear cuenta Nómina");
            System.out.println("4. Depositar");
            System.out.println("5. Retirar");
            System.out.println("6. Ver cuentas");
            System.out.println("7. Simular mes (Nómina)");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> crearCuentaAhorros();
                case 2 -> crearCuentaCorriente();
                case 3 -> crearCuentaNomina();
                case 4 -> depositar();
                case 5 -> retirar();
                case 6 -> mostrarCuentas();
                case 7 -> simularMesNomina();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }

    // ------------------ CREAR CUENTAS ------------------

    private static void crearCuentaAhorros() {
        System.out.print("Titular: ");
        String titular = sc.nextLine();
        System.out.println("su numero de cuenta es: " + banco.getListaCuentas().size());

        Cuenta cuenta = new CuentaAhorros(
                banco.getListaCuentas().size() + "",
                titular,
                100000,                 // saldo quemado
                "2026-01-01",           // fecha quemada
                Estado.ACTIVA           // estado quemado
        );

        System.out.println(banco.registrarCuenta(cuenta));
    }

    private static void crearCuentaCorriente() {
        System.out.print("Titular: ");
        String titular = sc.nextLine();
        System.out.println("su numero de cuenta es: " + banco.getListaCuentas().size());

        Cuenta cuenta = new CuentaCorriente(
                banco.getListaCuentas().size() + "",
                titular,
                50000,                 // saldo quemado
                "2026-01-01",           // fecha quemada
                Estado.ACTIVA,
                0                       // sobregiro quemado
        );

        System.out.println(banco.registrarCuenta(cuenta));
    }

    private static void crearCuentaNomina() {
        System.out.print("Titular: ");
        String titular = sc.nextLine();
        System.out.println("su numero de cuenta es: " + banco.getListaCuentas().size());

        Cuenta cuenta = new CuentaNomina(
                banco.getListaCuentas().size() + "",
                titular,
                0,                      // saldo inicial quemado
                "2026-01-01",           // fecha quemada
                Estado.ACTIVA,
                0 , 0                      // contador meses quemado
        );

        System.out.println(banco.registrarCuenta(cuenta));
    }

    // ------------------ OPERACIONES ------------------

    private static Cuenta buscarCuenta() {
        System.out.print("Número de cuenta: ");
        String nCuenta = sc.nextLine();
        Cuenta cuenta = banco.buscarCuenta(nCuenta);
        if (cuenta == null) {
            System.out.println("Cuenta no encontrada");
        }
        return cuenta;
    }

    private static void depositar() {
        Cuenta cuenta = buscarCuenta();
        if (cuenta == null) return;

        System.out.print("Monto a depositar: ");
        double monto = sc.nextDouble();
        sc.nextLine();

        if (cuenta instanceof CuentaNomina nomina) {
            nomina.recibirSaldo(monto);
            Cuenta nueva = nomina.revisarMeses();
            if (nueva != null) {
                banco.getListaCuentas().remove(cuenta);
                banco.getListaCuentas().add(nueva);
                System.out.println("Cuenta convertida automáticamente");
            }
        } else {
            cuenta.depositarCuenta(monto);
        }
    }

    private static void retirar() {
        Cuenta cuenta = buscarCuenta();
        if (cuenta == null) return;

        System.out.print("Monto a retirar: ");
        double monto = sc.nextDouble();
        sc.nextLine();

        try {
            cuenta.retirarCuenta(monto);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void mostrarCuentas() {
        for (Cuenta c : banco.getListaCuentas()) {
            System.out.println(c);
        }
    }

    // ------------------ SIMULACIÓN NÓMINA ------------------

    private static void simularMesNomina() {
        for (Cuenta c : banco.getListaCuentas()) {
            if (c instanceof CuentaNomina nomina) {
                nomina.setContadorMeses(nomina.getContadorMeses() + 1);
                Cuenta nueva = nomina.revisarMeses();
                if (nueva != null) {
                    banco.getListaCuentas().remove(c);
                    banco.getListaCuentas().add(nueva);
                    System.out.println("Cuenta nómina convertida a corriente");
                    break;
                }
            }
        }
    }
}
