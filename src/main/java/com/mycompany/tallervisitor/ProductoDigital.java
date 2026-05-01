/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallervisitor;

public class ProductoDigital implements Producto {
    private String nombre;
    private double precio;
    private String licencia;
    private int diasExpiracion;

    public ProductoDigital(String nombre, double precio, String licencia, int diasExpiracion) {
        this.nombre = nombre;
        this.precio = precio;
        this.licencia = licencia;
        this.diasExpiracion = diasExpiracion;
    }

    @Override
    public String getNombre() { return nombre; }
    @Override
    public double getPrecio() { return precio; }
    public String getLicencia() { return licencia; }
    public int getDiasExpiracion() { return diasExpiracion; }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }
}