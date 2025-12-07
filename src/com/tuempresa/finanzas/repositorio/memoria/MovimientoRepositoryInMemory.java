package com.tuempresa.finanzas.repositorio.memoria;

import com.tuempresa.finanzas.dominio.Movimiento;
import com.tuempresa.finanzas.repositorio.MovimientoRepository;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class MovimientoRepositoryInMemory implements MovimientoRepository {
    private final List<Movimiento> movimientos = new ArrayList<>();
    private long secuenciaId = 1L;

    @Override
    public Movimiento guardar(Movimiento movimiento) {
        if (movimiento.getId() == null) {
            movimiento.setId(secuenciaId++);
            movimientos.add(movimiento);
        }
        return movimiento;
    }

    @Override
    public List<Movimiento> obtenerTodos() {
        return new ArrayList<>(movimientos);
    }

    @Override
    public List<Movimiento> obtenerPorRangoFechas(LocalDate desde, LocalDate hasta) {
        return movimientos.stream()
                .filter(m -> !m.getFecha().isBefore(desde) && !m.getFecha().isAfter(hasta))
                .collect(Collectors.toList());
    }
}
