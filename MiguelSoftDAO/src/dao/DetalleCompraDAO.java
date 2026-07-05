package dao;

import conexion.Conexion;
import dto.DetalleCompraDTO;

import java.sql.*;

public class DetalleCompraDAO {

    Connection cn = Conexion.getConexion();

    public boolean insertarDetalle(DetalleCompraDTO d) {

        String sql = "INSERT INTO detalle_compra(idCompra,idProducto,cantidad,precio,subtotal) VALUES (?,?,?,?,?)";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, d.getIdCompra());
            ps.setInt(2, d.getIdProducto());
            ps.setInt(3, d.getCantidad());
            ps.setDouble(4, d.getPrecio());
            ps.setDouble(5, d.getSubtotal());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }
}
