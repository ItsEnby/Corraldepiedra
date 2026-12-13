package com.mycompany.corraldepiedra;

import java.awt.Dimension;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class InterfazUsuario {

    public void mostrarMenu(Catalogo catalogo) {

        String[] opciones = {
            "Ver catálogo de quesos",
            "Consultar un queso",
            "Registrar un nuevo queso",
            "Eliminar un queso",
            "Modificar un queso",
            "Comprar quesos",
            "Salir"
        };

        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(
                null,
                "Bienvenido a Corral de Piedra\nQuesos Gourmet Artesanales",
                "CORRAL DE PIEDRA",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opciones,
                opciones[0]
            );

            switch (opcion) {
                case 0:
                    verCatalogo(catalogo);
                    break;
                case 1:
                    consultarQueso(catalogo);
                    break;
                case 2:
                    registrarQueso(catalogo);
                    break;
                case 3:
                    eliminarQueso(catalogo);
                    break;
                case 4:
                    modificarQueso(catalogo);
                    break;
                case 5:
                    comprarQuesos(catalogo);
                    break;
                case 6:
                    JOptionPane.showMessageDialog(
                        null,
                        "Gracias por visitar Corral de Piedra.",
                        "HASTA PRONTO",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    break;
            }

        } while (opcion != 6 && opcion != -1);
    }

    private void verCatalogo(Catalogo catalogo) {
        ArrayList<Producto> lista = catalogo.getProductos();

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay quesos registrados en el catálogo.");
            return;
        }

        StringBuilder catalogoTexto = new StringBuilder();

        for (int i = 0; i < lista.size(); i++) {
            Producto p = lista.get(i);
            catalogoTexto.append("PRODUCTO ").append(i + 1).append("\n")
                         .append("Nombre: ").append(p.getNombre()).append("\n")
                         .append("Descripción: ").append(p.getDescripcion()).append("\n")
                         .append("Precio: ").append(p.getPrecio()).append("\n")
                         .append("Presentación: ").append(p.getPresentacion()).append("\n")
                         .append("Tipo: ").append(p.getTipo()).append("\n")
                         .append("--------------------------------------------------\n\n");
        }

        JTextArea areaTexto = new JTextArea(catalogoTexto.toString());
        areaTexto.setEditable(false);
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(areaTexto);
        scrollPane.setPreferredSize(new Dimension(450, 350));

        JOptionPane.showMessageDialog(
            null,
            scrollPane,
            "CATÁLOGO DE QUESOS (" + lista.size() + ")",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void consultarQueso(Catalogo catalogo) {
        if (catalogo.getProductos().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay quesos registrados.");
            return;
        }

        String seleccionado = seleccionarQueso(catalogo, "Selecciona el queso que deseas consultar:", "CONSULTAR QUESO", JOptionPane.QUESTION_MESSAGE);

        if (seleccionado != null) {
            for (Producto p : catalogo.getProductos()) {
                if (p.getNombre().equals(seleccionado)) {
                    String informacion =
                        "Nombre: " + p.getNombre() + "\n"
                        + "Descripción: " + p.getDescripcion() + "\n"
                        + "Precio: " + p.getPrecio() + "\n"
                        + "Presentación: " + p.getPresentacion() + "\n"
                        + "Tipo: " + p.getTipo();

                    JOptionPane.showMessageDialog(
                        null,
                        informacion,
                        "INFORMACIÓN DEL QUESO",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    break;
                }
            }
        }
    }

    private void registrarQueso(Catalogo catalogo) {
        String nombre = pedirDato("Nombre del queso:", "REGISTRAR QUESO", "");
        if (nombre == null) return;

        String descripcion = pedirDato("Descripción del queso:", "REGISTRAR QUESO", "");
        if (descripcion == null) return;

        String precio = pedirDato("Precio del queso:", "REGISTRAR QUESO", "$250 (Mayoreo 6+: $200)");
        if (precio == null) return;

        String presentacion = pedirDato("Presentación del queso (ej. 250 g y 500 g):", "REGISTRAR QUESO", "");
        if (presentacion == null) return;

        String tipo = pedirDato("Tipo de queso (ej. QUESO GOURMET):", "REGISTRAR QUESO", "");
        if (tipo == null) return;

        Producto nuevo = new Producto(nombre, descripcion, precio, presentacion, tipo);
        catalogo.getProductos().add(nuevo);
        catalogo.guardarProductos();

        JOptionPane.showMessageDialog(null, "¡Queso registrado correctamente!");
    }

    private void eliminarQueso(Catalogo catalogo) {
        if (catalogo.getProductos().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay quesos registrados.");
            return;
        }

        String seleccionado = seleccionarQueso(catalogo, "Selecciona el queso que deseas eliminar:", "ELIMINAR QUESO", JOptionPane.WARNING_MESSAGE);

        if (seleccionado != null) {
            int confirmar = JOptionPane.showConfirmDialog(
                null,
                "¿Estás seguro de eliminar \"" + seleccionado + "\"?",
                "CONFIRMAR ELIMINACIÓN",
                JOptionPane.YES_NO_OPTION
            );

            if (confirmar == JOptionPane.YES_OPTION) {
                ArrayList<Producto> lista = catalogo.getProductos();
                for (int i = 0; i < lista.size(); i++) {
                    if (lista.get(i).getNombre().equals(seleccionado)) {
                        lista.remove(i);
                        catalogo.guardarProductos();
                        JOptionPane.showMessageDialog(null, "¡Queso eliminado correctamente!");
                        break;
                    }
                }
            }
        }
    }

    private void modificarQueso(Catalogo catalogo) {
        if (catalogo.getProductos().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay quesos registrados.");
            return;
        }

        String seleccionado = seleccionarQueso(catalogo, "Selecciona el queso que deseas modificar:", "MODIFICAR QUESO", JOptionPane.QUESTION_MESSAGE);

        if (seleccionado != null) {
            for (Producto p : catalogo.getProductos()) {
                if (p.getNombre().equals(seleccionado)) {
                    String nombre = pedirDato("Nuevo nombre:", "MODIFICAR QUESO", p.getNombre());
                    if (nombre == null) return;

                    String descripcion = pedirDato("Nueva descripción:", "MODIFICAR QUESO", p.getDescripcion());
                    if (descripcion == null) return;

                    String precio = pedirDato("Nuevo precio:", "MODIFICAR QUESO", p.getPrecio());
                    if (precio == null) return;

                    String presentacion = pedirDato("Nueva presentación:", "MODIFICAR QUESO", p.getPresentacion());
                    if (presentacion == null) return;

                    String tipo = pedirDato("Nuevo tipo:", "MODIFICAR QUESO", p.getTipo());
                    if (tipo == null) return;

                    p.setNombre(nombre);
                    p.setDescripcion(descripcion);
                    p.setPrecio(precio);
                    p.setPresentacion(presentacion);
                    p.setTipo(tipo);

                    catalogo.guardarProductos();
                    JOptionPane.showMessageDialog(null, "¡Queso modificado correctamente!");
                    break;
                }
            }
        }
    }

    // --- FUNCIÓN: COMPRAR QUESOS ($250 unitario / $200 a partir de 6 piezas) ---

    private void comprarQuesos(Catalogo catalogo) {
        if (catalogo.getProductos().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay quesos disponibles para comprar.");
            return;
        }

        StringBuilder ticket = new StringBuilder();
        ticket.append("=========== TICKET DE COMPRA ===========\n")
              .append("            CORRAL DE PIEDRA\n")
              .append("       Quesos Gourmet Artesanales\n")
              .append("========================================\n\n");

        double total = 0.0;
        int totalPiezas = 0;

        while (true) {
            String seleccionado = seleccionarQueso(
                catalogo,
                "Precio unitario: $250 | A partir de 6 piezas: $200\nSelecciona el queso que deseas agregar al carrito:",
                "COMPRAR QUESOS",
                JOptionPane.QUESTION_MESSAGE
            );

            if (seleccionado == null) {
                if (totalPiezas == 0) {
                    return; // No compró nada, regresa al menú
                } else {
                    break; // Ya llevaba productos, pasa a generar el ticket
                }
            }

            Producto productoElegido = null;
            for (Producto p : catalogo.getProductos()) {
                if (p.getNombre().equals(seleccionado)) {
                    productoElegido = p;
                    break;
                }
            }

            if (productoElegido != null) {
                String presentacionElegida = productoElegido.getPresentacion();
                if (presentacionElegida.contains("250 g") && presentacionElegida.contains("500 g")) {
                    String[] presentaciones = {"250 g", "500 g"};
                    int opPres = JOptionPane.showOptionDialog(
                        null,
                        "Selecciona la presentación para " + productoElegido.getNombre() + ":",
                        "PRESENTACIÓN",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        presentaciones,
                        presentaciones[0]
                    );
                    if (opPres == -1) continue;
                    presentacionElegida = presentaciones[opPres];
                }

                int cantidad = pedirCantidad(productoElegido.getNombre());
                if (cantidad <= 0) {
                    continue;
                }

                totalPiezas += cantidad;

                // Cálculo del precio según la regla: $250 unitario, $200 a partir de 6 piezas
                double precioUnitario = calcularPrecioPorCantidad(productoElegido.getPrecio(), cantidad);
                double subtotal = precioUnitario * cantidad;
                total += subtotal;

                String etiquetaTarifa = (cantidad >= 6) ? " (Mayoreo)" : " (Unitario)";

                ticket.append("• ").append(productoElegido.getNombre())
                      .append(" (").append(presentacionElegida).append(")\n")
                      .append("  ").append(cantidad).append(" pza(s) x $")
                      .append(String.format("%.2f", precioUnitario))
                      .append(etiquetaTarifa)
                      .append(" = $").append(String.format("%.2f", subtotal)).append("\n\n");
            }

            int agregarMas = JOptionPane.showConfirmDialog(
                null,
                "Producto agregado al carrito.\n¿Deseas agregar otro queso?",
                "CARRITO DE COMPRAS",
                JOptionPane.YES_NO_OPTION
            );

            if (agregarMas != JOptionPane.YES_OPTION) {
                break;
            }
        }

        if (totalPiezas > 0) {
            String nombreCliente = pedirDato("Ingresa el nombre del cliente para el pedido:", "DATOS DEL CLIENTE", "");
            if (nombreCliente == null) {
                JOptionPane.showMessageDialog(null, "Compra cancelada.");
                return;
            }

            ticket.append("========================================\n")
                  .append("Cliente: ").append(nombreCliente).append("\n")
                  .append("Total de piezas: ").append(totalPiezas).append("\n")
                  .append(String.format("TOTAL A PAGAR: $%.2f\n", total))
                  .append("========================================\n")
                  .append("   ¡Gracias por su preferencia!");

            JTextArea areaTicket = new JTextArea(ticket.toString());
            areaTicket.setEditable(false);
            JScrollPane scrollTicket = new JScrollPane(areaTicket);
            scrollTicket.setPreferredSize(new Dimension(420, 360));

            JOptionPane.showMessageDialog(
                null,
                scrollTicket,
                "RESUMEN DE COMPRA",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // --- MÉTODOS AUXILIARES ---

    private String seleccionarQueso(Catalogo catalogo, String mensaje, String titulo, int tipoMensaje) {
        ArrayList<Producto> lista = catalogo.getProductos();
        String[] quesos = new String[lista.size()];

        for (int i = 0; i < lista.size(); i++) {
            quesos[i] = lista.get(i).getNombre();
        }

        return (String) JOptionPane.showInputDialog(
            null,
            mensaje,
            titulo,
            tipoMensaje,
            null,
            quesos,
            quesos[0]
        );
    }

    private String pedirDato(String mensaje, String titulo, String valorInicial) {
        while (true) {
            String dato = (String) JOptionPane.showInputDialog(
                null,
                mensaje,
                titulo,
                JOptionPane.QUESTION_MESSAGE,
                null,
                null,
                valorInicial
            );

            if (dato == null) {
                return null;
            }

            dato = dato.trim();

            if (dato.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Este campo no puede quedar vacío.", "AVISO", JOptionPane.WARNING_MESSAGE);
            } else if (dato.contains("|")) {
                JOptionPane.showMessageDialog(null, "No se permite usar el símbolo '|' en el texto.", "AVISO", JOptionPane.WARNING_MESSAGE);
            } else {
                return dato;
            }
        }
    }

    private int pedirCantidad(String nombreQueso) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(
                null,
                "¿Cuántas piezas de \"" + nombreQueso + "\" deseas comprar?\n(1 a 5 piezas: $250 c/u | 6 o más piezas: $200 c/u)",
                "CANTIDAD",
                JOptionPane.QUESTION_MESSAGE
            );

            if (entrada == null) {
                return -1;
            }

            try {
                int cantidad = Integer.parseInt(entrada.trim());
                if (cantidad > 0) {
                    return cantidad;
                } else {
                    JOptionPane.showMessageDialog(null, "Ingresa una cantidad mayor a 0.", "AVISO", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, ingresa un número entero válido.", "AVISO", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private double calcularPrecioPorCantidad(String precioTexto, int cantidad) {
        // Si es un precio personalizado numérico puro (ej. "300" o "$180"), lo respeta
        try {
            String limpio = precioTexto.replace("$", "").replace(",", "").trim();
            return Double.parseDouble(limpio);
        } catch (NumberFormatException e) {
            // Para los quesos estándar del catálogo: $250 unitario, $200 a partir de 6 piezas
            return (cantidad >= 6) ? 200.0 : 250.0;
        }
    }
}