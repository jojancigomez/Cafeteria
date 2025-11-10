/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cafeteria;

import com.mycompany.cafeteria.Clases.Cliente;
import com.mycompany.cafeteria.Clases.ItemPedido;
import com.mycompany.cafeteria.Clases.Pedido;
import com.mycompany.cafeteria.Clases.Promocion;
import com.mycompany.cafeteria.Enumeraciones.EstadoPedido;
import com.mycompany.cafeteria.Enumeraciones.Talla;

public class Cafeteria {

    public static void main(String[] args) {
        Promocion promo1 = new Promocion(1,"Descuento por temporada","Chocolate",Talla.MEDIANO,false,20,"06/11/2025");
        promo1.mostrarPromocion();
    Cliente cliente = new Cliente(1, "Jojanci", "Yazuni Zapotal", "2200377006");
        System.out.println("Cliente: " + cliente.nombre);
        System.out.println("RUC: " + cliente.RUC);
        
        ItemPedido itemPedidoUno = new ItemPedido(1, "latte", Talla.PEQUEÑO);
        itemPedidoUno.precio = 2.50;
        itemPedidoUno.agregarExtra("avena");
        itemPedidoUno.agregarExtra("canela");

       
        System.out.println("Item: " + itemPedidoUno.nombreBebida + " " + itemPedidoUno.talla + " " + itemPedidoUno.precio);
        System.out.print("Extras: ");
        boolean tieneExtras = false; 
        for (int i = 0; i < itemPedidoUno.extra.length(); i++) {    
            if (itemPedidoUno.extra[i] != null) {                 
                if (tieneExtras) System.out.print(", ");
                System.out.print(itemPedidoUno.extra[i]);
                tieneExtras = true;
            }
        }
        if (!tieneExtras) System.out.print("Ninguno");
        System.out.println(); 


        
        ItemPedido itemPedidoDos = new ItemPedido(2, "capuchino", Talla.MEDIANO);
        itemPedidoDos.precio = 3.00;
        itemPedidoDos.agregarExtra("leche entera");
        itemPedidoDos.agregarExtra("canela");

        
        System.out.println("Item: " + itemPedidoDos.nombreBebida + " " + itemPedidoDos.talla + " " + itemPedidoDos.precio);
        System.out.print("Extras: ");
        tieneExtras = false; // reutilizamos la variable (está en scope)
        for (int i = 0; i < itemPedidoDos.extra.length(); i++) {
            if(itemPedidoDos.extra[i]!=null){
                if (tieneExtras) System.out.print(", ");
                System.out.print(itemPedidoDos.extra[i]);
                tieneExtras = true;
            }
        }
          if (!tieneExtras) System.out.print("Ninguno");
        System.out.println();
        System.out.println("Precio: "+itemPedidoUno.precio);
        
        Pedido pedido = new Pedido(EstadoPedido.CREADO);
        pedido.identificacion = 1;
        pedido.fecha = "08-11-2025";
  
        pedido.agregarItems(itemPedidoUno);
        pedido.agregarItems(itemPedidoDos);

        pedido.calcularTotal();
        System.out.println("Pedido#"+pedido.identificacion);
        System.out.println("Estado: "+pedido.estadoPedido);
        System.out.println("Total: $"+pedido.total);
          

        
    }
}
