
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Categoria;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/SvCategoriaBuscar")
public class SvCategoriaBuscar extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");

        List<Categoria> categorias = control.buscarCategoriasPorNombre(nombre);

        request.setAttribute("categorias", categorias);

        request.getRequestDispatcher("/WEB-INF/vistas/categoria.jsp")
                .forward(request, response);
    }
}
