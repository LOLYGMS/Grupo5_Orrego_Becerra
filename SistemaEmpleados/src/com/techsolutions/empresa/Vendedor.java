package com.techsolutions.empresa;

public class Vendedor extends Empleado {
    private String zonaVentas;
    private double porcentajeComision;
    private double metaMensual;

    public Vendedor(String id, String nombre, double salarioBase,
                    String zonaVentas, double porcentajeComision, double metaMensual) {
        super(id, nombre, salarioBase);
        this.zonaVentas = zonaVentas;
        this.porcentajeComision = porcentajeComision;
        this.metaMensual = metaMensual;
    }

    // Getters y setters...

    @Override
    public double calcularSalario() {
        double comision = metaMensual * (porcentajeComision / 100);
        return salarioBase + comision;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║         VENDEDOR                 ║");
        System.out.println("╚══════════════════════════════════╝");
        super.mostrarInfo();
        System.out.println("Zona de ventas: " + zonaVentas);
        System.out.println("Porcentaje de comisión: " + porcentajeComision + "%");
        System.out.printf("Meta mensual: $%.2f%n", metaMensual);
        System.out.printf("Salario Total: $%.2f%n", calcularSalario());
    }

    @Override
    public String toString() {
        return "Vendedor{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                ", zonaVentas='" + zonaVentas + '\'' +
                ", porcentajeComision=" + porcentajeComision +
                ", metaMensual=" + metaMensual +
                '}';
    }
}