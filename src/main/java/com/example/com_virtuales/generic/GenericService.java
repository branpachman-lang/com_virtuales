package com.example.com_virtuales.generic;

import java.util.List;
import java.util.Optional;

public interface GenericService<T, ID> {
    List<T> listarTodos();
    Optional<T> buscarPorId(ID id);
    T guardar(T entidad);
    void eliminar(ID id);
}
