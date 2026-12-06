package com.docenteia.controlador;

import com.docenteia.dao.AreaDAO;
import com.docenteia.modelo.Area;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controlador del módulo de áreas.
 * GET: consultar, cargar para editar y eliminar.
 * POST: guardar (insertar o actualizar) los datos del formulario.
 *
 * @author Santiago Serna Mendoza
 */
@WebServlet("/areas")
public class AreaServlet extends HttpServlet {

    private final AreaDAO areaDao = new AreaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        try {
            if ("editar".equals(accion)) {
                int idArea = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("areaEditar", areaDao.buscarPorId(idArea));
            } else if ("eliminar".equals(accion)) {
                int idArea = Integer.parseInt(request.getParameter("id"));
                areaDao.eliminar(idArea);
                request.setAttribute("mensaje", "Área eliminada correctamente.");
            }
            request.setAttribute("areas", areaDao.listar());
        } catch (SQLException e) {
            request.setAttribute("error", "Error con la base de datos: " + e.getMessage());
        }
        request.getRequestDispatcher("areas.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String idTexto = request.getParameter("idArea");
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");

        if (nombre == null || nombre.trim().isEmpty()) {
            request.setAttribute("error", "El nombre del área es obligatorio.");
        } else {
            Area area = new Area(0, nombre.trim(), descripcion);
            try {
                if (idTexto == null || idTexto.isEmpty()) {
                    areaDao.insertar(area);
                    request.setAttribute("mensaje", "Área agregada correctamente.");
                } else {
                    area.setIdArea(Integer.parseInt(idTexto));
                    areaDao.actualizar(area);
                    request.setAttribute("mensaje", "Área actualizada correctamente.");
                }
            } catch (SQLException e) {
                request.setAttribute("error", "Error con la base de datos: " + e.getMessage());
            }
        }
        try {
            request.setAttribute("areas", areaDao.listar());
        } catch (SQLException e) {
            request.setAttribute("error", "Error con la base de datos: " + e.getMessage());
        }
        request.getRequestDispatcher("areas.jsp").forward(request, response);
    }
}