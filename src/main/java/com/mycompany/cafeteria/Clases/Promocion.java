/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafeteria.Clases;

import com.mycompany.cafeteria.Enumeraciones.Talla;

public class Promocion {
    public int identificador;
    public String descripcion;
    public String nombreBebida;
    public Talla talla;
    public boolean soloUnCliente;
    public double descuento;
    public String fecha;

    public Promocion(int identificador, String descripcion, String nombreBebida, Talla talla, boolean soloUnCliente, double descuento, String fecha) {
        this.identificador = identificador;
        this.descripcion = descripcion;
        this.nombreBebida = nombreBebida;
        this.talla = talla;
        this.soloUnCliente = soloUnCliente;
        this.descuento = descuento;
        this.fecha = fecha;
    }
    public double aplicarPromocion(double precioBase){
        double nuevoPrecio=precioBase-(precioBase*(descuento/100));
        return nuevoPrecio;
    }
    public void mostrarPromocion(){
        System.out.println("Promocion");
        System.out.println("ID Promocion"+identificador);
        System.out.println("Descripcion"+descripcion);
        System.out.println("Bebida"+nombreBebida+"Talla"+talla);
        System.out.println("Descuento"+descuento);
        System.out.println("Fecha"+fecha);
        System.out.println("Solo Un cliente"+(soloUnCliente?"Si":"No"));
    }

    Talla talla() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Object nombreBebida() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    int descuento() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
