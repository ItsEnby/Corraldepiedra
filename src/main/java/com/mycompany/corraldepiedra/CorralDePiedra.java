package com.mycompany.corraldepiedra;

public class CorralDePiedra {

    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();

        catalogo.cargarProductos();

        InterfazUsuario interfaz = new InterfazUsuario();
        interfaz.mostrarMenu(catalogo);
    }
}