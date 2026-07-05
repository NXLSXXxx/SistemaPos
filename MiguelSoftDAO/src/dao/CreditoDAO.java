package dao;

import conexion.Conexion;
import dto.CreditoDTO;

import java.sql.*;

public class CreditoDAO {

    Connection cn = Conexion.getConexion();

    public boolean crearCredito(CreditoDTO c) {

        String sql = "INSERT INTO creditos(idVenta,saldo,fechaInicio,fechaVencimiento,estado) VALUES (?,?,?,?,?)";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, c.getIdVenta());
            ps.setDouble(2, c.getSaldo());
            ps.setDate(3, c.getFechaInicio());
            ps.setDate(4, c.getFechaVencimiento());
            ps.setString(5, c.getEstado());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public boolean actualizarSaldo(int idCredito, double nuevoSaldo, String estado) {
        String sql = "UPDATE creditos SET saldo = ?, estado = ? WHERE idCredito = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setDouble(1, nuevoSaldo);
            ps.setString(2, estado);
            ps.setInt(3, idCredito);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public java.util.List<CreditoDTO> listarCreditos() {
        java.util.List<CreditoDTO> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM creditos ORDER BY fechaInicio DESC";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CreditoDTO c = new CreditoDTO();
                c.setIdCredito(rs.getInt("idCredito"));
                c.setIdVenta(rs.getInt("idVenta"));
                c.setSaldo(rs.getDouble("saldo"));
                c.setFechaInicio(rs.getDate("fechaInicio"));
                c.setFechaVencimiento(rs.getDate("fechaVencimiento"));
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }
}
