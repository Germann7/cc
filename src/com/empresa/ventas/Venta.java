package com.empresa.ventas;

public class Venta {
    public double calculoTotal(Producto producto ,int cantidad) {
        return producto.getPrecio()*cantidad;
    }
    public double caculoDescuento(Producto producto ,int cantidad,double descuento) {
        double total=calculoTotal(producto ,cantidad);
        return total=total-(total*descuento);
    }
    public double calculoImpuesto(Producto producto ,int cantidad,double impuestos) {
        double total=calculoTotal(producto,cantidad);
        return total=total+(total*impuestos);
    }
}
