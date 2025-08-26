/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventario;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author zunig
 */
public class Inventario {

    
    public static void main(String[] args) {
        int option =0;
        ArrayList<Producto> almacen = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while(option !=5){
            System.out.println("Menu:");
            System.out.println("Opcion 1: Agregar producto");
            System.out.println("Opcion 2: Eliminar producto");
            System.out.println("Opcion 3: Buscar producto");
            System.out.println("Opcion 4: Actualizar precio o cantidad de producto");
            System.out.println("Opcion 5: Salida");
            
            option = sc.nextInt();
            sc.nextLine();
        switch(option){
                case 1:
                    System.out.println("Ingresa el nombre del producto que desea agregar:)");
                    String nombre = sc.nextLine();
                    double precio = 0;
                    int cantidad = 0;
                    boolean error = false;
                    try{
                    System.out.println("Ingresa el precio:");
                    precio = sc.nextDouble();
                    }catch(Exception e){
                        System.out.println(e);
                        sc.nextLine();
                    }
                    if(!error){
                    try{
                    System.out.println("Ingrese la cantidad:");
                    cantidad = sc.nextInt();
                    sc.nextLine();
                    }catch(Exception e){
                        System.out.println(e);
                        error = true;
                        sc.nextLine();
                      }
                    }
                    if(!error){
                    Producto Producto = new Producto(nombre,precio,cantidad);
                    almacen.add(Producto);
                    System.out.println("Se agrego el producto correctamente :)");
                        System.out.println("Producto: " + nombre);
                        System.out.println("Precio: $" + precio);
                        System.out.println("Cantidad: " + cantidad + " piezas");
                    break;
                    }
                case 2://eliminar producto
                    System.out.println("Ingresa el nombre del producto que desea eliminar:");
                    String nombredelete = sc.nextLine();
                    boolean encontrado = false;
                    for (int i = 1; i < almacen.size(); i++) {
                        if (almacen.get(i).getNombre().equals(nombredelete)) {
                            almacen.remove(i);
                            System.out.println("Se elimino el producto correctamente :)");
                            System.out.println("Producto eliminado: " + nombredelete);
                            encontrado = true;
                            break;
                        }
                    }
                   if (!encontrado){
                        System.out.println("Error no se ha encontrado el Producto");
                    }
                    break;
                case 3://buscar producto
                    System.out.print("Ingresa el nombre del producto a buscar: ");
                    String nombreBuscar = sc.nextLine();
                    
                    boolean encontradoBuscar = false;
                    for (Producto p : almacen) {
                        if (p.getNombre().equals(nombreBuscar)) {
                            System.out.println("Producto encontrado: " + p);
                            encontradoBuscar = true;
                            break;
                        }
                    }
                    
                    if (!encontradoBuscar) {
                        System.out.println("Error, Producto no encontrado");
                    }
                    break;
                case 4:
                    System.out.print("Ingresa el nombre del producto que desesa actualizar: ");
                    String nombreActualizar = sc.nextLine();
                    
                    boolean encontradoActualizar = false;
                    for (Producto p : almacen) {
                        if (p.getNombre().equals(nombreActualizar)) {
                            System.out.println("Producto actual: " + p);
                            
                            System.out.println("Que deseas actualizar?");
                            System.out.println("1. Precio");
                            System.out.println("2. Cantidad");
                            System.out.println("3. Ambos");
                            
                            int opcionActualizar = sc.nextInt();
                            sc.nextLine();
                            
                            switch (opcionActualizar) {
                                case 1:
                                    System.out.print("Nuevo precio: ");
                                    double nuevoPrecio = sc.nextDouble();
                                    p.setPrecio(nuevoPrecio);
                                    
                                    break;
                                case 2:
                                    System.out.print("Nueva cantidad: ");
                                    int nuevaCantidad = sc.nextInt();
                                    p.setCantidad(nuevaCantidad);
                                    
                                    break;
                                case 3:
                                    System.out.print("Nuevo precio: ");
                                    nuevoPrecio = sc.nextDouble();
                                    System.out.print("Nueva cantidad: ");
                                    nuevaCantidad = sc.nextInt();
                                    p.setPrecio(nuevoPrecio);
                                    p.setCantidad(nuevaCantidad);
                                    System.out.println("Producto actualizado correctamente");
                                    break;
                                default:
                                    System.out.println("Error, intente nuevamenet");
                            }
                            encontradoActualizar = true;
                            break;
                        }
                    }
                    
                    if (!encontradoActualizar) {
                        System.out.println("Error, Producto no encontrado");
                    }
                    break;
                case 5:
                    System.out.println("Nos vemos pronto :)");
                    break;
                default:
                    System.out.println("Opcion invalida");       
            }
        }
    }
    
}
