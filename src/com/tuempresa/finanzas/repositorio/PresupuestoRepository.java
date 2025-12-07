package com.tuempresa.finanzas.repositorio;

import com.tuempresa.finanzas.dominio.PresupuestoMensual;
import java.util.Optional;

public interface PresupuestoRepository {
    PresupuestoMensual guardar(PresupuestoMensual p);
    Optional<PresupuestoMensual> obtenerPorMes(int anio, int mes);
}
