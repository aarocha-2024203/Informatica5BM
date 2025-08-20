package com.Informatica5BM.modelo;

import com.Informatica5BM.config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase ProductosDAO
 * Gestiona las operaciones de acceso a datos (CRUD) para la entidad Productos.
 * Utiliza JDBC para interactuar con la base de datos a través de procedimientos almacenados.
 */
public class ProductosDAO {

    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    int resp;

    /**
     * Lista todos los productos existentes en la base de datos.
     * @return Una lista de objetos Productos.
     */
    public List<Productos> listar() {
        String sql = "CALL sp_ListarProductos();";
        List<Productos> listaProductos = new ArrayList<>();
        try {
            con = cn.Conexion();
            ps = con.prepareCall(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Productos prod = new Productos();
                prod.setCodigoProducto(rs.getInt(1));
                prod.setNombreProducto(rs.getString(2));
                prod.setDescripcionProducto(rs.getString(3));
                prod.setPrecioProducto(rs.getDouble(4));
                prod.setStock(rs.getInt(5));
                prod.setCodigoCategoria(rs.getInt(6));
                listaProductos.add(prod);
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
        return listaProductos;
    }

    /**
     * Agrega un nuevo producto a la base de datos.
     * @param prod El objeto Productos a agregar.
     * @return El número de filas afectadas.
     */
    public int agregar(Productos prod) {
        String sql = "CALL sp_AgregarProducto(?, ?, ?, ?, ?);";
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, prod.getNombreProducto());
            ps.setString(2, prod.getDescripcionProducto());
            ps.setDouble(3, prod.getPrecioProducto());
            ps.setInt(4, prod.getStock());
            ps.setInt(5, prod.getCodigoCategoria());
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
     * Elimina un producto de la base de datos por su código.
     * @param codigoProducto El código del producto a eliminar.
     * @return El número de filas afectadas.
     */
    public int eliminar(int codigoProducto) {
        String sql = "CALL sp_EliminarProducto(?);";
        resp = 0;
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, codigoProducto);
            resp = ps.executeUpdate();
            System.out.println("Producto eliminado. Filas afectadas: " + resp);
        } catch (Exception e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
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
     * Busca un producto en la base de datos por su código.
     * @param codigoProducto El código del producto a buscar.
     * @return El objeto Productos encontrado, o null si no se encuentra.
     */
    public Productos buscar(int codigoProducto) {
        String sql = "CALL sp_BuscarProducto(?);";
        Productos prod = null;
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, codigoProducto);
            rs = ps.executeQuery();
            if (rs.next()) {
                prod = new Productos();
                prod.setCodigoProducto(rs.getInt(1));
                prod.setNombreProducto(rs.getString(2));
                prod.setDescripcionProducto(rs.getString(3));
                prod.setPrecioProducto(rs.getDouble(4));
                prod.setStock(rs.getInt(5));
                prod.setCodigoCategoria(rs.getInt(6));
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
        return prod;
    }

    /**
     * Actualiza un producto existente en la base de datos.
     * @param prod El objeto Productos con los datos actualizados.
     * @return El número de filas afectadas.
     */
    public int actualizar(Productos prod) {
        String sql = "call sp_EditarProducto(?, ?, ?, ?, ?, ?);";
        resp = 0;
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, prod.getCodigoProducto());
            ps.setString(2, prod.getNombreProducto());
            ps.setString(3, prod.getDescripcionProducto());
            ps.setDouble(4, prod.getPrecioProducto());
            ps.setInt(5, prod.getStock());
            ps.setInt(6, prod.getCodigoCategoria());
            resp = ps.executeUpdate();
            System.out.println("Producto actualizado. Filas afectadas: " + resp);
        } catch (Exception e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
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