
package com.app.persistencia;

import com.app.logica.Categoria;
import com.app.logica.Producto;
import java.util.List;

public class ControladoraPersistencia {

    // Producto
    ProductoJpaController ProductoJpa = new ProductoJpaController();

    // Categoria
    CategoriaJpaController CategoriaJpa = new CategoriaJpaController();

    // CREAR PRODUCTO
    public void crearProducto(Producto producto) {
        ProductoJpa.crear(producto);
    }

    // CREAR CATEGORIA
    public void crearCategoria(Categoria categoria) {
        CategoriaJpa.crear(categoria);
    }

    // BUSCAR UN PRODUCTO
    public Producto buscarProducto(int id) {
        return ProductoJpa.buscarUno(id);
    }

    // BUSCAR TODOS LOS PRODUCTOS
    public List<Producto> buscarTodosLosProductos() {
        return ProductoJpa.buscarTodos();
    }

    // BUSCAR UNA CATEGORIA
    public Categoria buscarCategoria(int id) {
        return CategoriaJpa.buscarUno(id);
    }

    // BUSCAR TODAS LAS CATEGORIAS
    public List<Categoria> buscarTodasLasCategorias() {
        return CategoriaJpa.buscarTodos();
    }

    // EDITAR PRODUCTO
    public void editarProducto(Producto producto) {
        ProductoJpa.editar(producto);
    }

    // ELIMINAR PRODUCTO
    public void eliminarProducto(int id) {
        ProductoJpa.eliminar(id);
    }

    // EDITAR CATEGORIA
    public void editarCategoria(Categoria categoria) {
        CategoriaJpa.editar(categoria);
    }

    // ELIMINAR CATEGORIA
    public void eliminarCategoria(int id) {
        CategoriaJpa.eliminar(id);
    }
    
    public List<Producto> buscarProductosPorNombre(String nombre) {
        return ProductoJpa.buscarPorNombreProducto(nombre);
    }

    public List<Categoria> buscarCategoriaPorNombre(String nombre) {
        return CategoriaJpa.buscarPorNombreCategoria(nombre);
    }
    
}
