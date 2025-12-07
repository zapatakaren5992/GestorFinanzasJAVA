package com.tuempresa.finanzas.repositorio;

import com.tuempresa.finanzas.dominio.Movimiento;
import java.time.LocalDate;
import java.util.List;

public interface MovimientoRepository {
    Movimiento guardar(Movimiento movimiento);
    List<Movimiento> obtenerTodos();
    List<Movimiento> obtenerPorRangoFechas(LocalDate desde, LocalDate hasta);
}
