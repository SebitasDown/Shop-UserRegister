package entity;

public class Rol {
    private int id_rol;
    private String nameRol;


    public Rol(String nameRol, int id_rol) {
        this.nameRol = nameRol;
        this.id_rol = id_rol;
    }

    public int getId_rol() {
        return id_rol;
    }

    public void setId_rol(int id_rol) {
        this.id_rol = id_rol;
    }

    public String getNameRol() {
        return nameRol;
    }

    public void setNameRol(String nameRol) {
        this.nameRol = nameRol;
    }

    @Override
    public String toString() {
        return "Rol:  " +
                "identificador: " + id_rol +
                " Rol:" + nameRol + '\'';
    }
}
