/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Huang.Eric;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author 芒果
 */
public class Bank {

    public static ArrayList<Account> cuentas = new ArrayList<Account>();

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Menu Principal ---");
        System.out.println("1- Consultar saldo");
        System.out.println("2- Ingresar dinero");
        System.out.println("3- Sacar dinero");
        System.out.println("4- Realizar transferencia");
        System.out.println("5- Salir");
        System.out.print("Ingrese una opcion: ");
        int opc = sc.nextInt();
        return opc;
    }

    public static double getBalanceByAccount(String accountHolder) {
        double balance = -1;
        for (Account account : cuentas) {
            if (account.getHolder().contains(accountHolder)) {
                balance = account.getBalance();
            }
        }
        return balance;
    }

    public static void checkBalance() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del titular: ");
        String nombre = sc.nextLine().toLowerCase();

        double balance = getBalanceByAccount(nombre);
        if (balance >= 0) {
            System.out.println("El saldo de la cuenta es: " + balance);
        } else {
            System.out.println("La cuenta no existe.");
        }
    }

    public static Account getAccountByHolder(String nombre) {
        for (Account account : cuentas) {
            if (account.getHolder().equalsIgnoreCase(nombre)) {
                return account;
            }
        }
        return null;
    }

    public static void depositMoney() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del titular: ");
        String nombre = sc.nextLine().toLowerCase();

        Account cuenta = getAccountByHolder(nombre);

        if (cuenta != null) {
            System.out.print("Ingrese la cantidad a ingresar: ");
            double ingreso = sc.nextDouble();
            if (ingreso > 0) {
                cuenta.setBalance(cuenta.getBalance() + ingreso);
                System.out.println("El dinero ha sido ingresado en la cuenta.");
            } else {
                System.out.println("La cantidad ingresada debe ser mayor a cero.");
            }
        } else {
            System.out.println("La cuenta no existe.");
        }
    }

    public static void withdrawMoney() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del titular: ");
        String nombre = sc.nextLine().toLowerCase();

        Account cuenta = getAccountByHolder(nombre);

        if (cuenta != null) {
            System.out.print("Ingrese la cantidad a retirar: ");
            double ingreso = sc.nextDouble();
            if (ingreso < cuenta.getBalance()) {
                cuenta.setBalance(cuenta.getBalance() - ingreso);
                System.out.println("El dinero ha sido retirado de la cuenta.");
            } else {
                System.out.println("No hay saldo suficiente.");
            }
        } else {
            System.out.println("La cuenta no existe.");
        }
    }

    public static void makeTransfer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del titular origen: ");
        String nombreOrigen = sc.nextLine().toLowerCase();
        Account cuentaOrigen = getAccountByHolder(nombreOrigen);
        if (cuentaOrigen != null) {
            System.out.print("Ingrese el nombre del titular destino: ");
            String nombreDestino = sc.nextLine().toLowerCase();
            Account cuentaDestino = getAccountByHolder(nombreDestino);
            if (cuentaDestino != null) {
                System.out.print("Ingrese la cantidad a transferir: ");
                double ingreso = sc.nextDouble();
                if (ingreso <= cuentaOrigen.getBalance()) {
                    cuentaOrigen.setBalance(cuentaOrigen.getBalance() - ingreso);
                    cuentaDestino.setBalance(cuentaDestino.getBalance() + ingreso);
                } else {
                    System.out.println("No hay saldo suficiente.");
                }
            } else {
                System.out.println("La cuenta no destino existe.");
            }
        } else {
            System.out.println("La cuenta no de origen existe.");
        }
    }

    public static void main(String[] args) {
        for (int i = 0; i < 2; i++) {
            Scanner sc = new Scanner(System.in);
            System.out.println("--- CUENTA " + (i + 1) + "---");
            System.out.println("Introduce tu nombre:");
            String holder = sc.nextLine().toLowerCase();
            System.out.println("Introduce el saldo inicial:");
            double balance = sc.nextDouble();

            cuentas.add(new Account(balance, holder));
        }

        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    makeTransfer();
                    break;
            }
        } while (opc != 5);
    }
}
