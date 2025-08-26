/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventario;

/**
 *
 * @author zunig
 */
public class Producto {
    //nombre, precio y cantidad
     private String nombre;
    private double precio;
    private int cantidad;

    @Override
    public String toString() {
        return "Producto: " + "nombre=" + nombre + ", precio=" + precio + ", cantidad=" + cantidad ;
    }
    public Producto(){
       
    }
    public Producto(String nombre){
        this.nombre=nombre;
        
    }
    public Producto(String nombre, double precio){
        this.nombre=nombre;
        this.precio=precio;
    }    
    public Producto(String nombre, double precio, int cantidad){
        this.nombre=nombre;
        this.precio=precio;
        this.cantidad=cantidad;
        
    }
 
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
