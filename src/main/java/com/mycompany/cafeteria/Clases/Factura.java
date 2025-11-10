/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafeteria.Clases;

import com.mycompany.cafeteria.Enumeraciones.TipoPago;


public class Factura {
    public int id;
    public TipoPago tipoPago;
    public double monto;
    public String RUC;
    public int idPedido;

    public Factura(int id, TipoPago tipoPago, double monto, String RUC, int idPedido) {
        this.id = id;
        this.tipoPago = tipoPago;
        this.monto = monto;
        this.RUC = RUC;
        this.idPedido = idPedido;
    }
    public void mostrarFactura(){
        System.out.println("Factura");
        System.out.println("ID Factura:"+id);
        System.out.println("ID Pedido:"+idPedido);
        System.out.println("Tipo de Pago:"+tipoPago);
        System.out.println("Monto:"+monto);
        System.out.println("RUC Cliente:"+RUC);
    }
     public boolean generarFactura(Pedido pedido, Cliente cliente){
         if (pedido != null && cliente != null && cliente.RUC != null && !cliente.RUC.isEmpty()) {
            this.monto = pedido.total;
            this.RUC = cliente.RUC;
            this.idPedido = pedido.identificacion;
            return true;
        }
        return true;
    }
    
}
