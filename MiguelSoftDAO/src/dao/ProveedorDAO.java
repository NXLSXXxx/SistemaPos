package dao;

import conexion.Conexion;
import dto.ProveedorDTO;
import interfaces.ICRUD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO implements ICRUD<ProveedorDTO> {

    Connection cn = Conexion.getConexion();

    @Override
    public List<ProveedorDTO> listar() {

        List<ProveedorDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM proveedores";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ProveedorDTO p = new ProveedorDTO();

                p.setIdProveedor(rs.getInt("idProveedor"));
                p.setRuc(rs.getString("ruc"));
                p.setNombre(rs.getString("nombre"));
                p.setTelefono(rs.getString("telefono"));
                p.setDireccion(rs.getString("direccion"));

                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    @Override
    public ProveedorDTO buscar(int id) {

        String sql = "SELECT * FROM proveedores WHERE idProveedor=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                ProveedorDTO p = new ProveedorDTO();

                p.setIdProveedor(rs.getInt("idProveedor"));
                p.setRuc(rs.getString("ruc"));
                p.setNombre(rs.getString("nombre"));
                p.setTelefono(rs.getString("telefono"));
                p.setDireccion(rs.getString("direccion"));

                return p;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean insertar(ProveedorDTO p) {

        String sql = "INSERT INTO proveedores(ruc,nombre,telefono,direccion) VALUES (?,?,?,?)";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, p.getRuc());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getDireccion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean actualizar(ProveedorDTO p) {

        String sql = "UPDATE proveedores SET ruc=?, nombre=?, telefono=?, direccion=? WHERE idProveedor=?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, p.getRuc());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getDireccion());
            ps.setInt(5, p.getIdProveedor());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM proveedores WHERE idProveedor=?";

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