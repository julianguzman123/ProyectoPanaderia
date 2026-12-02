
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/SvProductoCrear")
public class SvProductoCrear extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");
            double precio = Double.parseDouble(request.getParameter("precio"));
            int stock = Integer.parseInt(request.getParameter("stock"));

            Producto producto = new Producto();

            producto.setNombre(nombre);
            producto.setDescripcion(descripcion);
            producto.setPrecio(precio);
            producto.setStock(stock);

            control.crearProducto(producto);

            response.sendRedirect(request.getContextPath() + "/SvProductoListar");

        } catch (Exception e) {
            throw new ServletException("Error al crear el producto: " + e.getMessage(), e);
        }
    }
}
