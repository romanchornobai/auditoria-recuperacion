package examen.chornobai.roman.dao;

import java.util.List;

public interface DAO<T> {
    boolean insertar(T entidad);
    List<T> listarTodos();
    T buscarPorId(int id);
}