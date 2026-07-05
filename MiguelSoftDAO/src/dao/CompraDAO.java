package dao;

import conexion.Conexion;
import dto.CompraDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    Connection cn = Conexion.getConexion();

    public int crearCompra(CompraDTO c) {

        String sql = "INSERT INTO compras(idProveedor,idUsuario,fecha,total) VALUES (?,?,?,?)";

        try {

            PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, c.getIdProveedor());
            ps.setInt(2, c.getIdUsuario());
            ps.setTimestamp(3, c.getFecha());
            ps.setDouble(4, c.getTotal());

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
}
