package com.techsolutions.empresa;

public class Ingeniero extends Empleado {
    private String especialidad;
    private int añosExperiencia;
    private String lenguajes;

    public Ingeniero(String id, String nombre, double salarioBase,
                     String especialidad, int añosExperiencia, String lenguajes) {
        super(id, nombre, salarioBase);
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
        this.lenguajes = lenguajes;
    }

    // Getters y setters (puedes agregarlos si los necesitas)

    @Override
    public double calcularSalario() {
        double bonoExperiencia = salarioBase * (añosExperiencia * 0.05);
        return salarioBase + bonoExperiencia;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║         INGENIERO                ║");
        System.out.println("╚══════════════════════════════════╝");
        super.mostrarInfo();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Años de experiencia: " + añosExperiencia);
        System.out.println("Lenguajes: " + lenguajes);
        System.out.printf("Salario Total: $%.2f%n", calcularSalario());
    }

    @Override
    public String toString() {
        return "Ingeniero{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                ", especialidad='" + especialidad + '\'' +
                ", añosExperiencia=" + añosExperiencia +
                ", lenguajes='" + lenguajes + '\'' +
                '}';
    }
}