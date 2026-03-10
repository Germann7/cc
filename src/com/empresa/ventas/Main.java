package com.empresa.ventas;

public class Main {
    public static void main(String[] args) {
        Producto p=new Producto("Zapato",2);
        Venta v=new Venta();
        System.out.println("Total:"+v.calculoTotal(p,1));
        System.out.println("Total con descuento:"+v.caculoDescuento(p,1,0.21));
        System.out.println("Total con descuento:"+v.calculoImpuesto(p,3,1.21));
    }
}
