
package com.mycompany.tallervisitor;

import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        // 1. Crear la lista de productos mezclados
        List<Producto> productos = new ArrayList<>();
        productos.add(new ProductoFisico("Monitor 24 pulgadas", 200.0, 3.5, 15.0));
        productos.add(new ProductoFisico("Teclado Mecánico", 80.0, 1.2, 5.0));
        productos.add(new ProductoDigital("Licencia Antivirus", 50.0, "AV-2026-X1", 365));
        productos.add(new ProductoDigital("Suscripción IDE", 120.0, "IDE-PRO-99", 30));

        // 2. Instanciar los visitors
        Visitor reporteVisitor = new ReporteVisitor();
        Visitor impuestoVisitor = new ImpuestoVisitor();
        Visitor descuentoVisitor = new DescuentoVisitor();

        // 3. Procesar y mostrar en terminal
        System.out.println("=========================================");
        System.out.println("           REPORTE DE PRODUCTOS          ");
        System.out.println("=========================================");
        for (Producto p : productos) {
            p.accept(reporteVisitor);
        }

        System.out.println("\n=========================================");
        System.out.println("          CÁLCULO DE IMPUESTOS           ");
        System.out.println("=========================================");
        for (Producto p : productos) {
            p.accept(impuestoVisitor);
        }

        System.out.println("\n=========================================");
        System.out.println("          CÁLCULO DE DESCUENTOS          ");
        System.out.println("=========================================");
        for (Producto p : productos) {
            p.accept(descuentoVisitor);
        }
    }
}