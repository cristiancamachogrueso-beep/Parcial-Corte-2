/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.persona;



import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Registro {

    public static void main(String[] args) {
        List<Estudiantes> estudiantes = new ArrayList<>();
        Estudiantes e1 = new Estudiantes();
        e1.codigo = "2025001";
        e1.nombre = "Ana Perez";
        e1.grado = "10-A";
        e1.telefono = "3101112222";
        estudiantes.add(e1);

        Estudiantes e2 = new Estudiantes();
        e2.codigo = "2025002";
        e2.nombre = "Carlos Ruiz";
        e2.grado = "11-B";
        estudiantes.add(e2);

        Estudiantes e3 = new Estudiantes();
        e3.codigo = "2025003";
        e3.nombre = "María Gómez";
        e3.grado = "9-C";
        estudiantes.add(e3);

        List<Profesores> profesores = new ArrayList<>();
        profesores.add(new Profesores("Jose Martinez", "100200300", "Matematicas", 15.0, 120));
        profesores.add(new Profesores("Lucia Torres", "100200301", "Lengua", 18.0, 100));
        profesores.add(new Profesores("Andres Lopez", "100200302", "Fisica", 20.0, 90));
        profesores.add(new Profesores("Paola Sanchez", "100200303", "Historia", 12.0, 80));

        
        System.out.println("=== REPORTE: LISTA DE ESTUDIANTES ===");
        for (Estudiantes est : estudiantes) {
            System.out.println(est);
        }
        System.out.println();

        
        Collections.sort(profesores, Comparator.comparingDouble(Profesores::calcularSalario));

        System.out.println("=== REPORTE: PROFESORES ORDENADOS POR SALARIO (menor -> mayor) ===");
        double sumPrestaciones = 0.0;
        for (Profesores prof : profesores) {
            double salario = prof.calcularSalario();
            double prestaciones = prof.calcularPrestaciones();
            sumPrestaciones += prestaciones;
            System.out.printf("Cedula: %s | Nombre: %-15s | Area: %-12s | Salario: %8.2f | Prestaciones: %7.2f%n",
                    prof.cedula, prof.nombre, prof.area, salario, prestaciones);
        }

        System.out.println();
        System.out.printf("TOTAL PRESTACIONES SOCIALES: %.2f%n", sumPrestaciones);
        
    }
}
