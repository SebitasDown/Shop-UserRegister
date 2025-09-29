package entity;

public class Usuario {
    private int id_usuario;
    private String username;
    private String pass;
    private Rol rol;

    public Usuario(int id_usuario, String pass, String username, Rol rol) {
        this.id_usuario = id_usuario;
        this.pass = pass;
        this.username = username;
        this.rol = rol;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "Usuario:  " +
                " identificador: " + id_usuario +
                " Nombre: " + username + '\'' +
                "  Contraseña:'" + pass + '\'' +
                " Rol: " + rol
                ;
    }
}
