package model;

import interfaces.CRUD;

import java.util.List;

public class ProductoModel implements CRUD {

    @Override
    public List mostrar() {
        return List.of();
    }

    @Override
    public Object crear(Object obj) {
        return null;
    }

    @Override
    public Object buscarporid(int id) {
        return null;
    }

    @Override
    public boolean actualizar(Object obj) {
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        return false;
    }
}
