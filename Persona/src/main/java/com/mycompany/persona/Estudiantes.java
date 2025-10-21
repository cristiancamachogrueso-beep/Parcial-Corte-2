/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.persona;

/**
 *
 * @author crist
 */
public class Estudiantes extends Persona{
    public String codigo;
    public String grado;
    
    @Override
    public String toString() {
        return "Estudiante-"+ codigo+ "Grado del estudiante: "+ grado;
    }
}

