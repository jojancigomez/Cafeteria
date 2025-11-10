/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafeteria.Clases;

import com.mycompany.cafeteria.Enumeraciones.Talla;


public class ItemPedido {
    public int identificacion;
    public String nombreBebida;
    public Talla talla;
    public String extra;
    public double precio;
    public double descuentoPromocion;

    public ItemPedido(int identificacion, String nombreBebida, Talla talla) {
        this.identificacion = identificacion;
        this.nombreBebida = nombreBebida;
        this.talla = talla;
    }

    
    //METODOS
    
    public boolean agregarExtra(String nombre) {
    if (extra == null || extra.isEmpty()) {
        extra = nombre;
        return true;
    } else {
        return false; 
       }
    }
    
    public boolean cambiarTalla(Talla talla){
         if (talla != null) {
            this.talla = talla;
            return true;
        }
        return false;
    }
    
    public boolean eliminarExtra(String extra) {
    if (this.extra != null && this.extra.equals(extra)) {
        this.extra = null; 
        return true;
    }
    return false; 
    }
    
    public double aplicarPromocion(Promocion promocion,Cliente cliente ){
        if (promocion != null && 
            this.nombreBebida.equals(promocion.nombreBebida()) && 
            this.talla == promocion.talla()) {
            
            this.descuentoPromocion = this.precio * (promocion.descuento() / 100);
            return this.descuentoPromocion;
        }
        return 0.0;
        
    }

    @Override
    public String toString() {
        return "ItemPedido{" + "identificacion=" + identificacion + ", nombreBebida=" + nombreBebida + ", talla=" + talla + ", extra=" + extra + ", precio=" + precio + ", descuentoPromocion=" + descuentoPromocion + '}';
    }
    
}
