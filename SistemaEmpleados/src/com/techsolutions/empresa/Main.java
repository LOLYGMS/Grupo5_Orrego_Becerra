package com.techsolutions.empresa;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    static ArrayList<Empleado> empleados = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════╗");
        System.out.println("║          BIENVENIDO A TECHSOLUTIONS             ║");
        System.out.println("║        Sistema de Gestión de Empleados           ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");

        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            System.out.print("\nSelecciona una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    registrarIngeniero();
                    break;
                case 2:
                    registrarContador();
                    break;
                case 3:
                    registrarVendedor();
                    break;
                case 4:
                    mostrarTodosEmpleados();
                    break;
                case 5:
                    buscarEmpleado();
                    break;
                case 6:
                    calcularNominaTotal();
                    break;
                case 7:
                    System.out.println("\n¡Hasta luego!");
                    salir = true;
                    break;
                default:
                    System.out.println("❌ Opción inválida");
            }
        }
        sc.close();
    }

    static void mostrarMenu() {
        System.out.println("\n┌─────────────────────────────────────┐");
        System.out.println("│            MENÚ PRINCIPAL           │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│ 1) Registrar Ingeniero              │");
        System.out.println("│ 2) Registrar Contador               │");
        System.out.println("│ 3) Registrar Vendedor               │");
        System.out.println("│ 4) Mostrar Todos los Empleados      │");
        System.out.println("│ 5) Buscar Empleado por ID           │");
        System.out.println("│ 6) Calcular Nómina Total            │");
        System.out.println("│ 7) Salir                            │");
        System.out.println("└─────────────────────────────────────┘");
    }

    static void registrarIngeniero() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("📝 REGISTRAR NUEVO INGENIERO");
        System.out.println("════════════════════════════════════");

        System.out.print("ID del empleado: ");
        String id = sc.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();

        double salario = leerDoublePositivo("Salario base: $");
        sc.nextLine(); // limpiar

        System.out.print("Especialidad (ej: Programación, DevOps): ");
        String especialidad = sc.nextLine();

        int experiencia = leerEnteroNoNegativo("Años de experiencia: ");
        sc.nextLine();

        System.out.print("Lenguajes principales (ej: Java, Python, C++): ");
        String lenguajes = sc.nextLine();

        Ingeniero ing = new Ingeniero(id, nombre, salario, especialidad, experiencia, lenguajes);
        empleados.add(ing);
        System.out.println("\n✅ Ingeniero registrado exitosamente");
    }

    static void registrarContador() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("📝 REGISTRAR NUEVO CONTADOR");
        System.out.println("════════════════════════════════════");

        System.out.print("ID del empleado: ");
        String id = sc.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();

        double salario = leerDoublePositivo("Salario base: $");
        sc.nextLine();

        int clientes = leerEnteroNoNegativo("Cantidad de clientes a cargo: ");
        sc.nextLine();

        System.out.print("Tipo de certificación (ej: CPA, Contador Público): ");
        String certificacion = sc.nextLine();

        int auditorias = leerEnteroNoNegativo("Auditorías realizadas: ");
        sc.nextLine();

        Contador contador = new Contador(id, nombre, salario, clientes, certificacion, auditorias);
        empleados.add(contador);
        System.out.println("\n✅ Contador registrado exitosamente");
    }

    static void registrarVendedor() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("📝 REGISTRAR NUEVO VENDEDOR");
        System.out.println("════════════════════════════════════");

        System.out.print("ID del empleado: ");
        String id = sc.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();

        double salario = leerDoublePositivo("Salario base: $");
        sc.nextLine();

        System.out.print("Zona de ventas (ej: Centro, Sur, Norte): ");
        String zona = sc.nextLine();

        double comision = leerDoublePositivo("Porcentaje de comisión (%): ");
        sc.nextLine();

        double meta = leerDoublePositivo("Meta mensual: $");
        sc.nextLine();

        Vendedor vendedor = new Vendedor(id, nombre, salario, zona, comision, meta);
        empleados.add(vendedor);
        System.out.println("\n✅ Vendedor registrado exitosamente");
    }

    // Métodos de validación con try-catch
    static double leerDoublePositivo(String mensaje) {
        double valor = 0;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print(mensaje);
                valor = sc.nextDouble();
                if (valor <= 0) {
                    throw new Exception("El valor debe ser positivo");
                }
                valido = true;
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
                sc.nextLine(); // limpiar buffer
            }
        }
        return valor;
    }

    static int leerEnteroNoNegativo(String mensaje) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print(mensaje);
                valor = sc.nextInt();
                if (valor < 0) {
                    throw new Exception("El valor no puede ser negativo");
                }
                valido = true;
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
                sc.nextLine();
            }
        }
        return valor;
    }

    static void mostrarTodosEmpleados() {
        if (empleados.isEmpty()) {
            System.out.println("\n❌ No hay empleados registrados");
            return;
        }
        System.out.println("\n════════════════════════════════════");
        System.out.println("📋 LISTADO DE TODOS LOS EMPLEADOS");
        System.out.println("════════════════════════════════════");
        for (int i = 0; i < empleados.size(); i++) {
            System.out.println("\n[Empleado " + (i + 1) + "]");
            empleados.get(i).mostrarInfo();
        }
    }

    static void buscarEmpleado() {
        System.out.print("\nIngresa el ID del empleado a buscar: ");
        String idBuscado = sc.nextLine();
        boolean encontrado = false;
        for (Empleado emp : empleados) {
            if (emp.getId().equals(idBuscado)) {
                System.out.println();
                emp.mostrarInfo();
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("\n❌ Empleado con ID '" + idBuscado + "' no encontrado");
        }
    }

    static void calcularNominaTotal() {
        if (empleados.isEmpty()) {
            System.out.println("\n❌ No hay empleados registrados para calcular nómina");
            return;
        }
        double total = 0;
        for (Empleado emp : empleados) {
            total += emp.calcularSalario();
        }
        System.out.printf("\n💰 Nómina Total de la empresa: $%.2f%n", total);
    }
}