
package com.mycompany.tallervisitor;

public class DescuentoVisitor implements Visitor {
    @Override
    public void visit(ProductoFisico p) {
        double descuento = p.getPrecio() * 0.05;
        double precioFinal = p.getPrecio() - descuento;
        System.out.println("Físico - " + p.getNombre() + ": Original = $" + p.getPrecio() + " | Descuento(5%) = $" + descuento + " | Final = $" + precioFinal);
    }

    @Override
    public void visit(ProductoDigital p) {
        double descuento = p.getPrecio() * 0.10;
        double precioFinal = p.getPrecio() - descuento;
        System.out.println("Digital - " + p.getNombre() + ": Original = $" + p.getPrecio() + " | Descuento(10%) = $" + descuento + " | Final = $" + precioFinal);
    }
}