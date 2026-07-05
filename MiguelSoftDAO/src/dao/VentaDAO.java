package dao;

import conexion.Conexion;
import dto.VentaDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    Connection cn = Conexion.getConexion();

    public int crearVenta(VentaDTO v) {

    String sql = "INSERT INTO ventas(idCliente,idUsuario,fecha,total,tipoPago) VALUES (?,?,?,?,?)";

    try {

        PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, v.getIdCliente());
        ps.setInt(2, v.getIdUsuario());
        ps.setTimestamp(3, v.getFecha());
        ps.setDouble(4, v.getTotal());
        ps.setString(5, v.getTipoPago());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }

    return 0;
}

    public List<VentaDTO> listarVentas() {
        List<VentaDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM ventas ORDER BY fecha DESC";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                VentaDTO v = new VentaDTO();
                v.setIdVenta(rs.getInt("idVenta"));
                v.setIdCliente(rs.getInt("idCliente"));
                v.setIdUsuario(rs.getInt("idUsuario"));
                v.setFecha(rs.getTimestamp("fecha"));
                v.setTotal(rs.getDouble("total"));
                v.setTipoPago(rs.getString("tipoPago"));
                lista.add(v);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }
}