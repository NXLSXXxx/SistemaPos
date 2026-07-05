package dto;

public class UsuarioDTO {

    private int idUsuario;
    private int idRol;
    private String nombre;
    private String usuario;
    private String password;
    private boolean estado;

    public UsuarioDTO() {
    }

    public UsuarioDTO(int idUsuario, int idRol, String nombre,
            String usuario, String password, boolean estado) {

        this.idUsuario = idUsuario;
        this.idRol = idRol;
        this.nombre = nombre;
        this.usuario = usuario;
        this.password = password;
        this.estado = estado;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

}