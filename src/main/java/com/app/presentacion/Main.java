
package com.app.presentacion;

import com.app.logica.Producto;
import com.app.logica.Categoria;
import com.app.logica.ControladoraLogica;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // INSTANCIAR DOS PRODUCTOS
        Producto prod1 = new Producto("Pan Flauta", "Pan tradicional", 1500, 20);
        Producto prod2 = new Producto("Medialunas", "Medialunas de manteca", 800, 30);

        // INSTANCIAR DOS CATEGORIAS
        Categoria cat1 = new Categoria("Panes", "Diferentes tipos de panes");
        Categoria cat2 = new Categoria("Facturas", "Facturas dulces y saladas");

        ControladoraLogica control = new ControladoraLogica();

        try {
            // CREAR DOS PRODUCTOS
            control.crearProducto(prod1);
            control.crearProducto(prod2);

            // CREAR DOS CATEGORIAS
            control.crearCategoria(cat1);
            control.crearCategoria(cat2);

        } catch (Exception e) {
            System.out.println("No se pudo crear el elemento: " + e.getMessage());
        }

        // ----- LECTURA DE PRODUCTOS -----

        System.out.println("=== TODOS LOS PRODUCTOS ===");

        List<Producto> productos = control.listarProductos();

        for (Producto P : productos) {
            System.out.println(P);
        }

        System.out.println("=== BUSCAR PRODUCTO CON ID 1 ===");

        Producto encontrado = control.buscarUnProducto(1);

        if (encontrado != null) {
            System.out.println(encontrado);
        } else {
            System.out.println("No existe ese producto con ese id");
        }

        // ----- LECTURA DE CATEGORIAS -----

        System.out.println("=== TODAS LAS CATEGORIAS ===");

        List<Categoria> categorias = control.listarCategorias();

        for (Categoria C : categorias) {
            System.out.println(C);
        }

        System.out.println("=== BUSCAR CATEGORIA CON ID 1 ===");

        Categoria encontrada = control.buscarUnaCategoria(1);

        if (encontrada != null) {
            System.out.println(encontrada);
        } else {
            System.out.println("No existe esa categoria con ese id");
        }
    }
}
