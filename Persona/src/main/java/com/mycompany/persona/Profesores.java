/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.persona;

/**
 *
 * @author crist
 */

public class Profesores extends Persona {
    public String cedula;
    public String area;
    public double salarioHora;
    public double horasDictadas;

    
    public Profesores(String nombre, String cedula, String area, double salarioHora, double horasDictadas) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.area = area;
        this.salarioHora = salarioHora;
        this.horasDictadas = horasDictadas;
    }

    
    public double calcularSalario() {
        return calcularSalario(true);
    }

    
    public double calcularSalario(boolean incluirBonificacion) {
        double base = salarioHora * horasDictadas;
        if (incluirBonificacion) {
            return base * 0.2; 
        } else {
            return base;
        }
    }

    
    public double calcularPrestaciones() {
        return calcularSalario() * 0.17;
    }

    @Override
    public String toString() {
        return String.format("Profesor[%s] - %s, Area: %s, SalarioMensual: ",
                cedula, nombre, area, calcularSalario());
    }
}

