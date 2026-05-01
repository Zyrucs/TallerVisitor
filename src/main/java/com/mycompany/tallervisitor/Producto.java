/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallervisitor;

public interface Producto {
    String getNombre();
    double getPrecio();
    void accept(Visitor v);
}