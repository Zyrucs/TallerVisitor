/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallervisitor;

public class ReporteVisitor implements Visitor {
    @Override
    public void visit(ProductoFisico p) {
        double total = p.getPrecio() + p.getCostoEnvio();
        System.out.println("Físico: " + p.getNombre() + " | Precio: $" + p.getPrecio() + " | Peso: " + p.getPeso() + "kg | Envío: $" + p.getCostoEnvio() + " | Total base: $" + total);
    }

    @Override
    public void visit(ProductoDigital p) {
        System.out.println("Digital: " + p.getNombre() + " | Precio: $" + p.getPrecio() + " | Licencia: " + p.getLicencia() + " | Expira en: " + p.getDiasExpiracion() + " días | Total base: $" + p.getPrecio());
    }
}