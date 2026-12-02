
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Categoria;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/SvCategoriaCrear")
public class SvCategoriaCrear extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");

            Categoria categoria = new Categoria();

            categoria.setNombre(nombre);
            categoria.setDescripcion(descripcion);

            control.crearCategoria(categoria);

            response.sendRedirect(request.getContextPath() + "/SvCategoriaListar");

        } catch (Exception e) {
            throw new ServletException("Error al crear la categoria: " + e.getMessage(), e);
        }
    }
}
