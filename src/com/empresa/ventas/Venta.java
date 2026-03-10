package com.empresa.ventas;

public class Venta {
    public double calculoTotal(Producto producto ,int cantidad) {
        return producto.getPrecio()*cantidad;
    }
}
