package dao;

import conexion.Conexion;
import dto.ProductoDTO;
import interfaces.ICRUD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO implements ICRUD<ProductoDTO> {

    Connection cn = Conexion.getConexion();

    @Override
    public List<ProductoDTO> listar() {

        List<ProductoDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ProductoDTO p = new ProductoDTO();

                p.setIdProducto(rs.getInt("idProducto"));
                p.setIdCategoria(rs.getInt("idCategoria"));
                p.setCodigo(rs.getString("codigo"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecioCompra(rs.getDouble("precioCompra"));
                p.setPrecioVenta(rs.getDouble("precioVenta"));
                p.setStock(rs.getInt("stock"));
                p.setEstado(rs.getBoolean("estado"));

                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    @Override
    public ProductoDTO buscar(int id) {

        String sql = "SELECT * FROM productos WHERE idProducto=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                ProductoDTO p = new ProductoDTO();

                p.setIdProducto(rs.getInt("idProducto"));
                p.setIdCategoria(rs.getInt("idCategoria"));
                p.setCodigo(rs.getString("codigo"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecioCompra(rs.getDouble("precioCompra"));
                p.setPrecioVenta(rs.getDouble("precioVenta"));
                p.setStock(rs.getInt("stock"));
                p.setEstado(rs.getBoolean("estado"));

                return p;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean insertar(ProductoDTO p) {

        String sql = "INSERT INTO productos(idCategoria,codigo,descripcion,precioCompra,precioVenta,stock,estado) VALUES (?,?,?,?,?,?,?)";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, p.getIdCategoria());
            ps.setString(2, p.getCodigo());
            ps.setString(3, p.getDescripcion());
            ps.setDouble(4, p.getPrecioCompra());
            ps.setDouble(5, p.getPrecioVenta());
            ps.setInt(6, p.getStock());
            ps.setBoolean(7, p.isEstado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean actualizar(ProductoDTO p) {

        String sql = "UPDATE productos SET idCategoria=?, codigo=?, descripcion=?, precioCompra=?, precioVenta=?, stock=?, estado=? WHERE idProducto=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, p.getIdCategoria());
            ps.setString(2, p.getCodigo());
            ps.setString(3, p.getDescripcion());
            ps.setDouble(4, p.getPrecioCompra());
            ps.setDouble(5, p.getPrecioVenta());
            ps.setInt(6, p.getStock());
            ps.setBoolean(7, p.isEstado());
            ps.setInt(8, p.getIdProducto());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM productos WHERE idProducto=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public boolean descontarStock(int idProducto, int cantidad) {
        String sql = "UPDATE productos SET stock = stock - ? WHERE idProducto = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, cantidad);
            ps.setInt(2, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public boolean aumentarStock(int idProducto, int cantidad) {
        String sql = "UPDATE productos SET stock = stock + ? WHERE idProducto = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, cantidad);
            ps.setInt(2, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }
}