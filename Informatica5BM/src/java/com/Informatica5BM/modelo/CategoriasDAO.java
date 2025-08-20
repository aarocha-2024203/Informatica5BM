package com.Informatica5BM.modelo;

import com.Informatica5BM.config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase CategoriasDAO
 * Gestiona las operaciones de acceso a datos (CRUD) para la entidad Categorias.
 * Utiliza JDBC para interactuar con la base de datos a través de procedimientos almacenados.
 */
public class CategoriasDAO {

    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    int resp;

    /**
     * Lista todas las categorías existentes en la base de datos.
     * @return Una lista de objetos Categorias.
     */
    public List<Categorias> listar() {
        String sql = "call sp_ListarCategoria();";
        List<Categorias> listaCategorias = new ArrayList<>();
        try {
            con = cn.Conexion();
            ps = con.prepareCall(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Categorias cat = new Categorias();
                cat.setCodigoCategoria(rs.getInt(1));
                cat.setNombreCategoria(rs.getString(2));
                cat.setDescripcionCategoria(rs.getString(3));
                listaCategorias.add(cat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return listaCategorias;
    }

    /**
     * Agrega una nueva categoría a la base de datos.
     * @param cat El objeto Categorias a agregar.
     * @return El número de filas afectadas.
     */
    public int agregar(Categorias cat) {
        String sql = "call sp_AgregarCategoria(?, ?);";
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, cat.getNombreCategoria());
            ps.setString(2, cat.getDescripcionCategoria());
            resp = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return resp;
    }

    /**
     * Elimina una categoría de la base de datos por su código.
     * @param codigoCategoria El código de la categoría a eliminar.
     * @return El número de filas afectadas.
     */
    public int eliminar(int codigoCategoria) {
        String sql = "call sp_EliminarCategoria(?);";
        resp = 0;
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, codigoCategoria);
            resp = ps.executeUpdate();
            System.out.println("Categoría eliminada. Filas afectadas: " + resp);
        } catch (Exception e) {
            System.out.println("Error al eliminar categoría: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return resp;
    }

    /**
     * Busca una categoría en la base de datos por su código.
     * @param codigoCategoria El código de la categoría a buscar.
     * @return El objeto Categorias encontrado, o null si no se encuentra.
     */
    public Categorias buscar(int codigoCategoria) {
        String sql = "call sp_BuscarCategoria(?);";
        Categorias cat = null;
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, codigoCategoria);
            rs = ps.executeQuery();
            if (rs.next()) {
                cat = new Categorias();
                cat.setCodigoCategoria(rs.getInt(1));
                cat.setNombreCategoria(rs.getString(2));
                cat.setDescripcionCategoria(rs.getString(3));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cat;
    }

    /**
     * Actualiza una categoría existente en la base de datos.
     * @param cat El objeto Categorias con los datos actualizados.
     * @return El número de filas afectadas.
     */
    public int actualizar(Categorias cat) {
        String sql = "call sp_EditarCategoria(?, ?, ?);";
        resp = 0;
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, cat.getCodigoCategoria());
            ps.setString(2, cat.getNombreCategoria());
            ps.setString(3, cat.getDescripcionCategoria());
            resp = ps.executeUpdate();
            System.out.println("Categoría actualizada. Filas afectadas: " + resp);
        } catch (Exception e) {
            System.out.println("Error al actualizar categoría: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return resp;
    }
}
