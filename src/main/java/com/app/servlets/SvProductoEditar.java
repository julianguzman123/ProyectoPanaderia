
package com.app.servlets;

import com.app.logica.ControladoraLogica;
import com.app.logica.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/SvProductoEditar")
public class SvProductoEditar extends HttpServlet {

    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idTexto = request.getParameter("id");

        try {
            int id = Integer.parseInt(idTexto);

            Producto producto = control.buscarUnProducto(id);

            if (producto == null) {
                response.sendRedirect(request.getContextPath() + "/SvProductoListar?error=Producto+no+encontrado");
                return;
            }

            request.setAttribute("producto", producto);

            request.getRequestDispatcher("/WEB-INF/vistas/editarProducto.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/SvProductoListar?error=ID+invalido");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Producto producto = control.buscarUnProducto(id);

            if (producto == null) {
                response.sendRedirect(request.getContextPath() + "/SvProductoListar?error=Producto+no+encontrado");
                return;
            }

            producto.setNombre(request.getParameter("nombre"));
            producto.setDescripcion(request.getParameter("descripcion"));
            producto.setPrecio(Double.parseDouble(request.getParameter("precio")));
            producto.setStock(Integer.parseInt(request.getParameter("stock")));

            control.editarProducto(producto);

            response.sendRedirect(request.getContextPath() + "/SvProductoListar");

        } catch (Exception e) {
            String error = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
            response.sendRedirect(request.getContextPath() + "/SvProductoListar?error=" + error);
        }
    }
}
