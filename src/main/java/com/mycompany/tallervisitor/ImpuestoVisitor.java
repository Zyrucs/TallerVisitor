/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallervisitor;

public class ImpuestoVisitor implements Visitor {
    @Override
    public void visit(ProductoFisico p) {
        double impuestoBase = p.getPrecio() * 0.19;
        double impuestoEnvio = p.getCostoEnvio() * 0.02;
        double impuestoTotal = impuestoBase + impuestoEnvio;
        double total = p.getPrecio() + impuestoTotal;
        System.out.println("Físico - " + p.getNombre() + ": Impuesto = $" + impuestoTotal + " | Total = $" + total);
    }

    @Override
    public void visit(ProductoDigital p) {
        double impuestoTotal = p.getPrecio() * 0.19;
        double total = p.getPrecio() + impuestoTotal;
        System.out.println("Digital - " + p.getNombre() + ": Impuesto = $" + impuestoTotal + " | Total = $" + total);
    }
}