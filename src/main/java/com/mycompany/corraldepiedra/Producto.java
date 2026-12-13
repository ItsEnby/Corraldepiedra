package com.mycompany.corraldepiedra;

public class Producto {

    // Atributos
    private String nombre;
    private String descripcion;
    private String precio;
    private String presentacion;
    private String tipo;

    // Constructor
    public Producto(
            String nombre, 
            String descripcion, 
            String precio, 
            String presentacion,
            String tipo) 
    {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.presentacion = presentacion;
        this.tipo = tipo;
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Método para mostrar información
    public void mostrarInformacion() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Precio: " + precio);
        System.out.println("Presentación: " + presentacion);
        System.out.println("Tipo: " + tipo);
    }
}