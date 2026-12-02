package com.app.servlets;

import com.app.logica.Categoria;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/SvCategoriaEditar")
public class SvCategoriaEditar extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    // Cargar la categoria que vamos a editar
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Categoria categoria = control.buscarUnaCategoria(id);

        request.setAttribute("categoria", categoria);

        request.getRequestDispatcher("/WEB-INF/vistas/editarCategoria.jsp").forward(request, response);
    }

    // Guardar los cambios de la categoria
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Categoria categoria = control.buscarUnaCategoria(id);

            categoria.setNombre(request.getParameter("nombre"));
            categoria.setDescripcion(request.getParameter("descripcion"));

            control.editarCategoria(categoria);

            response.sendRedirect(request.getContextPath() + "/SvCategoriaListar");

        } catch (Exception e) {
            throw new ServletException("Error al editar la categoria: " + e.getMessage(), e);
        }
    }
}