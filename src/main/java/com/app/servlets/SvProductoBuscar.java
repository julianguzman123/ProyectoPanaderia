
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/SvProductoBuscar")
public class SvProductoBuscar extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");

        List<Producto> productos = control.buscarProductosPorNombre(nombre);

        request.setAttribute("productos", productos);

        request.getRequestDispatcher("/WEB-INF/vistas/producto.jsp")
                .forward(request, response);
    }
}
