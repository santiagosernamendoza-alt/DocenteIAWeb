package com.docenteia.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión con la base de datos docente_ia.
 *
 * @author Santiago Serna Mendoza
 */
public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/docente_ia"
            + "?useSSL=false&allowPublicKeyRetrieval=true&characterEncoding=UTF-8";
    private static final String USUARIO = "docente_app";
    private static final String CLAVE = "DocenteIA2026";

    public static Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de MySQL", e);
        }
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}