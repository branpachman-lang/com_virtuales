package com.example.com_virtuales.generic;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public abstract class GenericServiceImpl<T, ID> implements GenericService<T, ID> {

    protected abstract JpaRepository<T, ID> getRepository();

    @Override
    public List<T> listarTodos() {
        return getRepository().findAll();
    }

    @Override
    public Optional<T> buscarPorId(ID id) {
        return getRepository().findById(id);
    }

    @Override
    public T guardar(T entidad) {
        return getRepository().save(entidad);
    }

    @Override
    public void eliminar(ID id) {
        getRepository().deleteById(id);
    }
}
