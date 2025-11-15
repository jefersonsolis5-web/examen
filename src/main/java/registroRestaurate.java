/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenrestaurante;

/**
 *
 * @author °Jeferson°
 */

// CLASE PADRE
class Pedido {
    protected String codigo;
    protected String alimento;
    protected int cantidad;
    
    // Constructor
    public Pedido(String codigo, String alimento, int cantidad) {
        this.codigo = codigo;
        this.alimento = alimento;
        this.cantidad = cantidad;
    }
    
    // Getters
    public String getCodigo() {
        return codigo;
    }
    
    public String getAlimento() {
        return alimento;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    // Setters
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}

// CLASE HIJA
public class registroRestaurante extends Pedido {
    private double precio;
    
    // Constructor
    public registroRestaurante(String codigo, String alimento, int cantidad, double precio) {
        super(codigo, alimento, cantidad);
        this.precio = precio;
    }
    
    // Getter y Setter del precio
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    // Método para calcular el total
    public double calcularTotal() {
        return cantidad * precio;
    }
    
    // Método toString para mostrar la información
    @Override
    public String toString() {
        return String.format("Código: %-8s | Alimento: %-20s | Cantidad: %3d | Precio: Q%7.2f | Total: Q%8.2f",
                           codigo, alimento, cantidad, precio, calcularTotal());
    }
}