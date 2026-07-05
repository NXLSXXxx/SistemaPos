package dao;

import conexion.Conexion;
import dto.ClienteDTO;
import interfaces.ICRUD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements ICRUD<ClienteDTO> {

    Connection cn = Conexion.getConexion();

    @Override
    public List<ClienteDTO> listar() {

        List<ClienteDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ClienteDTO c = new ClienteDTO();

                c.setIdCliente(rs.getInt("idCliente"));
                c.setDni(rs.getString("dni"));
                c.setNombre(rs.getString("nombre"));
                c.setTelefono(rs.getString("telefono"));
                c.setDireccion(rs.getString("direccion"));

                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    @Override
    public ClienteDTO buscar(int id) {

        String sql = "SELECT * FROM clientes WHERE idCliente=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                ClienteDTO c = new ClienteDTO();

                c.setIdCliente(rs.getInt("idCliente"));
                c.setDni(rs.getString("dni"));
                c.setNombre(rs.getString("nombre"));
                c.setTelefono(rs.getString("telefono"));
                c.setDireccion(rs.getString("direccion"));

                return c;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean insertar(ClienteDTO c) {

        String sql = "INSERT INTO clientes(dni,nombre,telefono,direccion) VALUES (?,?,?,?)";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, c.getDni());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getDireccion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean actualizar(ClienteDTO c) {

        String sql = "UPDATE clientes SET dni=?, nombre=?, telefono=?, direccion=? WHERE idCliente=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, c.getDni());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getDireccion());
            ps.setInt(5, c.getIdCliente());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM clientes WHERE idCliente=?";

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