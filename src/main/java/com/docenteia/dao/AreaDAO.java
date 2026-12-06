package com.docenteia.dao;

import com.docenteia.modelo.Area;
import com.docenteia.modelo.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla area: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * @author Santiago Serna Mendoza
 */
public class AreaDAO {

    private static final String SQL_LISTAR =
            "SELECT id_area, nombre, descripcion FROM area ORDER BY id_area";
    private static final String SQL_BUSCAR =
            "SELECT id_area, nombre, descripcion FROM area WHERE id_area = ?";
    private static final String SQL_INSERTAR =
            "INSERT INTO area (nombre, descripcion) VALUES (?, ?)";
    private static final String SQL_ACTUALIZAR =
            "UPDATE area SET nombre = ?, descripcion = ? WHERE id_area = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM area WHERE id_area = ?";

    /** CONSULTA: devuelve todas las áreas. */
    public List<Area> listar() throws SQLException {
        List<Area> areas = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                areas.add(new Area(rs.getInt("id_area"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")));
            }
        }
        return areas;
    }

    /** CONSULTA: busca un área por su id. */
    public Area buscarPorId(int idArea) throws SQLException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR)) {
            ps.setInt(1, idArea);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Area(rs.getInt("id_area"),
                            rs.getString("nombre"),
                            rs.getString("descripcion"));
                }
            }
        }
        return null;
    }

    /** INSERCIÓN: guarda un área nueva. */
    public void insertar(Area area) throws SQLException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR)) {
            ps.setString(1, area.getNombre());
            ps.setString(2, area.getDescripcion());
            ps.executeUpdate();
        }
    }

    /** ACTUALIZACIÓN: modifica un área existente. */
    public void actualizar(Area area) throws SQLException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {
            ps.setString(1, area.getNombre());
            ps.setString(2, area.getDescripcion());
            ps.setInt(3, area.getIdArea());
            ps.executeUpdate();
        }
    }

    /** ELIMINACIÓN: borra un área por su id. */
    public void eliminar(int idArea) throws SQLException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {
            ps.setInt(1, idArea);
            ps.executeUpdate();
        }
    }
}