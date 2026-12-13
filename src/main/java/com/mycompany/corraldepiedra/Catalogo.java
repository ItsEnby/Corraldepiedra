package com.mycompany.corraldepiedra;

import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Catalogo {

    // Lista de productos
    private ArrayList<Producto> productos;

    // Constructor
    public Catalogo() {

        productos = new ArrayList<>();

        // Crear los cinco quesos iniciales con el precio establecido
        productos.add(new Producto(
            "Queso de Hierbas Finas",
            "Queso de pasta chedarizada con albahaca, romero, estragon y oregano.",
            "$250 (Mayoreo 6+: $200)",
            "250 g y 500 g",
            "QUESO GOURMET"
        ));

        productos.add(new Producto(
            "Queso Provolonne Ahumado",
            "Queso semimaduro ahumado 36 horas con madera de cedro.",
            "$250 (Mayoreo 6+: $200)",
            "250 g y 500 g",
            "QUESO ARTESANAL"
        ));

        productos.add(new Producto(
            "Queso tipo Menonita",
            "Sabor suave, queso de pasta dura con cobertura de cera.",
            "$250 (Mayoreo 6+: $200)",
            "250 g y 500 g",
            "SELECCION ESPECIAL"
        ));

        productos.add(new Producto(
            "Queso Curado en Vino Tinto",
            "Sabor intenso y pasta suave, con un tiempo de cura aproximado de 25 dias.",
            "$250 (Mayoreo 6+: $200)",
            "250 g y 500 g",
            "QUESO GOURMET"
        ));

        productos.add(new Producto(
            "Queso Curado con Ceniza",
            "Sabor intenso y pasta suave, curado con cenizas del Provolonne Ahumado. Contiene nuez moscada natural.",
            "$250 (Mayoreo 6+: $200)",
            "250 g y 500 g",
            "SELECCION ESPECIAL"
        ));
    }

    // Obtener la lista de productos
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    // Guardar productos en un archivo
    public void guardarProductos() {

        try {
            FileWriter escritor = new FileWriter("productos.txt");

            for (int i = 0; i < productos.size(); i++) {
                Producto p = productos.get(i);

                escritor.write(
                    p.getNombre() + "|" +
                    p.getDescripcion() + "|" +
                    p.getPrecio() + "|" +
                    p.getPresentacion() + "|" +
                    p.getTipo() + "\n"
                );
            }

            escritor.close();
            System.out.println("Productos guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar los productos.");
        }
    }

    // Cargar productos desde un archivo
    public void cargarProductos() {

        File archivo = new File("productos.txt");

        if (!archivo.exists()) {
            return;
        }

        productos.clear();

        try {
            BufferedReader lector = new BufferedReader(
                new FileReader(archivo)
            );

            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split("\\|");

                if (datos.length == 5) {
                    Producto nuevo = new Producto(
                        datos[0],
                        datos[1],
                        datos[2],
                        datos[3],
                        datos[4]
                    );

                    productos.add(nuevo);
                }
            }

            lector.close();
            System.out.println("Productos cargados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al leer los productos.");
        }
    }
}