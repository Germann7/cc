package com.empresa.ventas;

public class Main {
    public static void main(String[] args) {
        Producto p=new Producto("Zapato",2);
        Venta v=new Venta();
        System.out.println("Total:"+v.calculoTotal(p,1));
    }
}
