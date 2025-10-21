/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.persona;
/**
 *
 * @author crist
 */

public class Persona {
    public String nombre;
    public String direccion;
    public String telefono;
    public String nacimiento;
    public int edad;

    @Override
    public String toString() {
        return "Nombre: " +nombre+ "Edad: "+ edad+ "Direccion: "+ direccion+ "Telofono: "+ telefono+ "nacimiento: "+ nacimiento;
    }
}


