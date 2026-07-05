package dao;

import conexion.Conexion;
import dto.PagoCreditoDTO;

import java.sql.*;

public class PagoCreditoDAO {

    Connection cn = Conexion.getConexion();

    public boolean insertarPago(PagoCreditoDTO p) {

        String sql = "INSERT INTO pagos_credito(idCredito,fecha,monto) VALUES (?,?,?)";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, p.getIdCredito());
            ps.setDate(2, p.getFecha());
            ps.setDouble(3, p.getMonto());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }
}
