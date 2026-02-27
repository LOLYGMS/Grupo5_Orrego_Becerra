package com.techsolutions.empresa;

public class Contador extends Empleado {
    private int clientesAcargo;
    private String tipoCertificacion;
    private int auditoriasRealizadas;

    public Contador(String id, String nombre, double salarioBase,
                    int clientesAcargo, String tipoCertificacion, int auditoriasRealizadas) {
        super(id, nombre, salarioBase);
        this.clientesAcargo = clientesAcargo;
        this.tipoCertificacion = tipoCertificacion;
        this.auditoriasRealizadas = auditoriasRealizadas;
    }

    // Getters y setters...

    @Override
    public double calcularSalario() {
        double bonificacionClientes = clientesAcargo * 500;
        return salarioBase + bonificacionClientes;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("════════════════════════════════════");
        System.out.println("📊 Información del CONTADOR");
        System.out.println("════════════════════════════════════");
        super.mostrarInfo();
        System.out.println("Certificación: " + tipoCertificacion);
        System.out.println("Clientes a Cargo: " + clientesAcargo);
        System.out.println("Auditorías Realizadas: " + auditoriasRealizadas);
        System.out.printf("Salario Total: $%.2f%n", calcularSalario());
        System.out.println("════════════════════════════════════");
    }

    @Override
    public String toString() {
        return "Contador{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                ", clientesAcargo=" + clientesAcargo +
                ", tipoCertificacion='" + tipoCertificacion + '\'' +
                ", auditoriasRealizadas=" + auditoriasRealizadas +
                '}';
    }
}