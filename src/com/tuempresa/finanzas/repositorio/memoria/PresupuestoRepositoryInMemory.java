package com.tuempresa.finanzas.repositorio.memoria;

import com.tuempresa.finanzas.dominio.PresupuestoMensual;
import com.tuempresa.finanzas.repositorio.PresupuestoRepository;
import java.util.*;

public class PresupuestoRepositoryInMemory implements PresupuestoRepository {
    private final List<PresupuestoMensual> lista = new ArrayList<>();

    @Override
    public PresupuestoMensual guardar(PresupuestoMensual p) {
        lista.removeIf(x -> x.getAnio() == p.getAnio() && x.getMes() == p.getMes());
        lista.add(p);
        return p;
    }

    @Override
    public Optional<PresupuestoMensual> obtenerPorMes(int anio, int mes) {
        return lista.stream()
                .filter(x -> x.getAnio() == anio && x.getMes() == mes)
                .findFirst();
    }
}
