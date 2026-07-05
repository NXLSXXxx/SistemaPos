package dao;

import conexion.Conexion;
import dto.UsuarioDTO;
import interfaces.ICRUD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO implements ICRUD<UsuarioDTO> {

    Connection cn = Conexion.getConexion();

    @Override
    public List<UsuarioDTO> listar() {

        List<UsuarioDTO> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                UsuarioDTO u = new UsuarioDTO();

                u.setIdUsuario(rs.getInt("idUsuario"));
                u.setIdRol(rs.getInt("idRol"));
                u.setNombre(rs.getString("nombre"));
                u.setUsuario(rs.getString("usuario"));
                u.setPassword(rs.getString("password"));
                u.setEstado(rs.getBoolean("estado"));

                lista.add(u);
            }

        } catch (SQLException e) {
            System.out.println("Error listar usuarios: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public UsuarioDTO buscar(int id) {

        String sql = "SELECT * FROM usuarios WHERE idUsuario=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                UsuarioDTO u = new UsuarioDTO();

                u.setIdUsuario(rs.getInt("idUsuario"));
                u.setIdRol(rs.getInt("idRol"));
                u.setNombre(rs.getString("nombre"));
                u.setUsuario(rs.getString("usuario"));
                u.setPassword(rs.getString("password"));
                u.setEstado(rs.getBoolean("estado"));

                return u;
            }

        } catch (SQLException e) {
            System.out.println("Error buscar usuario: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean insertar(UsuarioDTO u) {

        String sql = "INSERT INTO usuarios(idRol,nombre,usuario,password,estado) VALUES (?,?,?,?,?)";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, u.getIdRol());
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getUsuario());
            ps.setString(4, u.getPassword());
            ps.setBoolean(5, u.isEstado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error insertar usuario: " + e.getMessage());
        }

        return false;
    }

    @Override
    public boolean actualizar(UsuarioDTO u) {

        String sql = "UPDATE usuarios SET idRol=?, nombre=?, usuario=?, password=?, estado=? WHERE idUsuario=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, u.getIdRol());
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getUsuario());
            ps.setString(4, u.getPassword());
            ps.setBoolean(5, u.isEstado());
            ps.setInt(6, u.getIdUsuario());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error actualizar usuario: " + e.getMessage());
        }

        return false;
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM usuarios WHERE idUsuario=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error eliminar usuario: " + e.getMessage());
        }

        return false;
    }

    public UsuarioDTO login(String usuario, String password) {
        String sql = "SELECT * FROM usuarios WHERE usuario=? AND password=? AND estado=1";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                UsuarioDTO u = new UsuarioDTO();
                u.setIdUsuario(rs.getInt("idUsuario"));
                u.setIdRol(rs.getInt("idRol"));
                u.setNombre(rs.getString("nombre"));
                u.setUsuario(rs.getString("usuario"));
                u.setPassword(rs.getString("password"));
                u.setEstado(rs.getBoolean("estado"));
                return u;
            }
        } catch (SQLException e) {
            System.out.println("Error en login: " + e.getMessage());
        }
        return null;
    }
}