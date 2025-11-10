/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafeteria.Clases;

import com.mycompany.cafeteria.Enumeraciones.EstadoPedido;

public class Pedido {
    public int identificacion;
    public EstadoPedido estadoPedido;
    public double descuento;
    public String Cancelado;
    public double total;
    public String fecha;
    public ItemPedido[] items;
    private String cancelado;

    public Pedido(int identificacion, EstadoPedido estadoPedido, double descuento, String Cancelado, double total, String fecha, ItemPedido[] items, String cancelado) {
        this.identificacion = identificacion;
        this.estadoPedido = estadoPedido;
        this.descuento = descuento;
        this.Cancelado = Cancelado;
        this.total = total;
        this.fecha = fecha;
        this.items = items;
        this.cancelado = cancelado;
    }
    //METODOS

    public Pedido(EstadoPedido estadoPedido) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public boolean  agregarObservacion(String observacion){
          if (observacion != null && !observacion.trim().isEmpty()) {
            this.cancelado = observacion;
            return true;
        }
        return false;
    }
    
    public boolean cambiarEstado(EstadoPedido estadoPedido){
        if (estadoPedido != null) {
            this.estadoPedido = estadoPedido;
            return true;
        }
        return true;
    }
    
    public  boolean cancelarPedido( String motivo){
        this.estadoPedido= EstadoPedido.CANCELADO;
        this.cancelado =motivo;
        return true;
    }
    
    public double calcularDescuento(double porcentaje){
        if (porcentaje >= 0 && porcentaje <= 100) {
            this.descuento = porcentaje;
            double subtotal = calcularSubtotal();
            double montoDescuento = subtotal * (porcentaje / 100);
            this.total = subtotal - montoDescuento;
            return montoDescuento;
        }
        return 0;
    }
    
    public double calcularTotal(){
        double subtotal = calcularSubtotal();
        double descuentoAplicado = subtotal * (descuento / 100);
        this.total = subtotal - descuentoAplicado;
        return this.total;
    }
    
    private double calcularSubtotal() {
        double subtotal = 0.0;
        for (ItemPedido item : items) {
            if (item != null) {
                subtotal += item.precio;
            }
        }
        return subtotal;
    }
    
    public boolean agregarItems(ItemPedido item){
        boolean respuesta =false;
         for (int i = 0; i < items.length; i++) {
            if(item != null){
                items[i] = item;
                respuesta = true;
            }
        }
        return respuesta;
    }
    
     private boolean estaCancelado() {
        return this.estadoPedido == EstadoPedido.CANCELADO;
    }
     
    public boolean eliminarItems(ItemPedido item){
        if (item != null && !estaCancelado()) {
            for (int i = 0; i < items.length; i++) {
                if (items[i] != null && items[i].equals(item)) {
                    items[i] = null;
                    calcularTotal(); 
                    return true;
                }
            }
        }
    return true;
    }
}     

