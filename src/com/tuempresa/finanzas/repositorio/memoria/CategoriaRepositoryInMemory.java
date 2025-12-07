package com.tuempresa.finanzas.repositorio.memoria;

import com.tuempresa.finanzas.dominio.CategoriaGasto;
import com.tuempresa.finanzas.repositorio.CategoriaRepository;
import java.util.*;

public class CategoriaRepositoryInMemory implements CategoriaRepository {
    private final List<CategoriaGasto> categorias = new ArrayList<>();
    private long secuenciaId = 1L;

    @Override
    public CategoriaGasto guardar(CategoriaGasto categoria) {
        if (categoria.getId() == null) {
            categoria.setId(secuenciaId++);
            categorias.add(categoria);
        }
        return categoria;
    }

    @Override
    public List<CategoriaGasto> obtenerTodas() {
        return new ArrayList<>(categorias);
    }

    @Override
    public Optional<CategoriaGasto> buscarPorId(Long id) {
        return categorias.stream().filter(c -> c.getId().equals(id)).findFirst();
    }
}
