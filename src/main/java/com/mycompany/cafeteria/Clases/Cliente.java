/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafeteria.Clases;

public class Cliente {
    public int identificador;
    public String nombre;
    public String direccion;
    public String RUC;
    

    public Cliente(int identificador, String nombre, String direccion, String RUC) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.direccion = direccion;
        this.RUC = RUC;
        
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Cliente{" + "identificador=" + identificador + ", nombre=" + nombre + ", direccion=" + direccion + ", RUC=" + RUC;
    }
    
    
    
}
