
package com.app.logica;

import java.util.List;

import com.app.persistencia.ControladoraPersistencia;

public class ControladoraLogica {

    // La controladora de persistencia se encarga de hablar con la BD.
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    // ----- PRODUCTO -----

    // CREAR PRODUCTO
    public void crearProducto(Producto prod) throws Exception {

        if (prod.getNombre() == null || prod.getNombre().trim().isEmpty()) {
            throw new Exception("El producto debe tener un nombre.");
        }

        if (prod.getDescripcion() == null || prod.getDescripcion().trim().isEmpty()) {
            throw new Exception("El producto debe tener una descripcion.");
        }

        if (prod.getPrecio() <= 0) {
            throw new Exception("El precio debe ser mayor a 0.");
        }

        if (prod.getStock() < 0) {
            throw new Exception("El stock no puede ser negativo.");
        }

        controlPersis.crearProducto(prod);
    }

    // BUSCAR UN PRODUCTO
    public Producto buscarUnProducto(int id) {
        return controlPersis.buscarProducto(id);
    }

    // LISTAR TODOS LOS PRODUCTOS
    public List<Producto> listarProductos() {
        return controlPersis.buscarTodosLosProductos();
    }

    // BUSCAR PRODUCTOS POR NOMBRE
    public List<Producto> buscarProductosPorNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return listarProductos();
        }

        return controlPersis.buscarProductosPorNombre(nombre.trim());
    }

    // EDITAR PRODUCTO
    public void editarProducto(Producto prod) throws Exception {

        Producto existente = controlPersis.buscarProducto(prod.getId());

        if (existente == null) {
            throw new Exception("No existe un producto con ese ID.");
        }

        if (prod.getNombre() == null || prod.getNombre().trim().isEmpty()) {
            throw new Exception("El producto debe tener un nombre.");
        }

        if (prod.getDescripcion() == null || prod.getDescripcion().trim().isEmpty()) {
            throw new Exception("El producto debe tener una descripcion.");
        }

        if (prod.getPrecio() <= 0) {
            throw new Exception("El precio debe ser mayor a 0.");
        }

        if (prod.getStock() < 0) {
            throw new Exception("El stock no puede ser negativo.");
        }

        controlPersis.editarProducto(prod);
    }

    // ELIMINAR PRODUCTO
    public void eliminarProducto(int id) throws Exception {

        if (controlPersis.buscarProducto(id) == null) {
            throw new Exception("No existe un producto con ese ID.");
        }

        controlPersis.eliminarProducto(id);
    }

    // ----- CATEGORIA -----

    // CREAR CATEGORIA
    public void crearCategoria(Categoria cat) throws Exception {

        if (cat.getNombre() == null || cat.getNombre().trim().isEmpty()) {
            throw new Exception("La categoria debe tener un nombre.");
        }

        if (cat.getDescripcion() == null || cat.getDescripcion().trim().isEmpty()) {
            throw new Exception("La categoria debe tener una descripcion.");
        }

        controlPersis.crearCategoria(cat);
    }

    // BUSCAR UNA CATEGORIA
    public Categoria buscarUnaCategoria(int id) {
        return controlPersis.buscarCategoria(id);
    }

    // LISTAR TODAS LAS CATEGORIAS
    public List<Categoria> listarCategorias() {
        return controlPersis.buscarTodasLasCategorias();
    }

    // BUSCAR CATEGORIAS POR NOMBRE
    public List<Categoria> buscarCategoriasPorNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return listarCategorias();
        }

        return controlPersis.buscarCategoriaPorNombre(nombre.trim());
    }

    // EDITAR CATEGORIA
    public void editarCategoria(Categoria cat) throws Exception {

        Categoria existente = controlPersis.buscarCategoria(cat.getId());

        if (existente == null) {
            throw new Exception("No existe una categoria con ese ID.");
        }

        if (cat.getNombre() == null || cat.getNombre().trim().isEmpty()) {
            throw new Exception("La categoria debe tener un nombre.");
        }

        if (cat.getDescripcion() == null || cat.getDescripcion().trim().isEmpty()) {
            throw new Exception("La categoria debe tener una descripcion.");
        }

        controlPersis.editarCategoria(cat);
    }

    // ELIMINAR CATEGORIA
    public void eliminarCategoria(int id) throws Exception {

        if (controlPersis.buscarCategoria(id) == null) {
            throw new Exception("No existe una categoria con ese ID.");
        }

        controlPersis.eliminarCategoria(id);
    }
}
