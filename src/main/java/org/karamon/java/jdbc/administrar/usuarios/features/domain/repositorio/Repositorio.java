package org.karamon.java.jdbc.administrar.usuarios.features.domain.repositorio;

import java.util.List;

public interface Repositorio<T> {
    List<T> listar();
    T porId(Long id);
    void guardar(T t);
    void eliminar(Long id);
}
