package dao;

import conexion.Conexion;
import dto.CategoriaDTO;
import interfaces.ICRUD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO implements ICRUD<CategoriaDTO> {

    Connection cn = Conexion.getConexion();

    @Override
    public List<CategoriaDTO> listar() {

        List<CategoriaDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM categorias";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CategoriaDTO c = new CategoriaDTO();

                c.setIdCategoria(rs.getInt("idCategoria"));
                c.setNombre(rs.getString("nombre"));

                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    @Override
    public CategoriaDTO buscar(int id) {

        String sql = "SELECT * FROM categorias WHERE idCategoria=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                CategoriaDTO c = new CategoriaDTO();

                c.setIdCategoria(rs.getInt("idCategoria"));
                c.setNombre(rs.getString("nombre"));

                return c;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean insertar(CategoriaDTO c) {

        String sql = "INSERT INTO categorias(nombre) VALUES (?)";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, c.getNombre());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean actualizar(CategoriaDTO c) {

        String sql = "UPDATE categorias SET nombre=? WHERE idCategoria=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getIdCategoria());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM categorias WHERE idCategoria=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }
}