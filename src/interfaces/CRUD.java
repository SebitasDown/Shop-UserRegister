package interfaces;

import java.util.List;

public interface CRUD <Objeto>{
    List<Objeto> mostrar();
    Objeto crear(Objeto obj);
    Objeto buscarporid(int id);
    boolean actualizar(Objeto obj);
    boolean eliminar(int id);
}
