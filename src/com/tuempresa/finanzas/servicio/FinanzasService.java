package com.tuempresa.finanzas.servicio;

import com.tuempresa.finanzas.dominio.*;
import com.tuempresa.finanzas.repositorio.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class FinanzasService {
    private final CategoriaRepository categoriaRepo;
    private final MovimientoRepository movimientoRepo;
    private final PresupuestoRepository presupuestoRepo;

    public FinanzasService(CategoriaRepository catRepo, MovimientoRepository movRepo, PresupuestoRepository presRepo) {
        this.categoriaRepo = catRepo;
        this.movimientoRepo = movRepo;
        this.presupuestoRepo = presRepo;
    }

    public void registrarCategoria(String nombre, String tipo) {
        CategoriaGasto c = new CategoriaGasto(nombre, tipo);
        categoriaRepo.guardar(c);
    }

    public CategoriaGasto buscarCategoriaPorId(Long id) {
        return categoriaRepo.buscarPorId(id).orElse(null);
    }

    public void registrarMovimiento(String tipo, double monto, LocalDate fecha, CategoriaGasto categoria, String descripcion) {
        Movimiento m = new Movimiento(tipo, monto, fecha, categoria, descripcion);
        movimientoRepo.guardar(m);
    }

    public List<Movimiento> listarMovimientosDeMes(int anio, int mes) {
        LocalDate desde = LocalDate.of(anio, mes, 1);
        LocalDate hasta = desde.withDayOfMonth(desde.lengthOfMonth());
        return movimientoRepo.obtenerPorRangoFechas(desde, hasta);
    }

    public ResumenMensual obtenerResumenMensual(int anio, int mes) {
        List<Movimiento> movs = listarMovimientosDeMes(anio, mes);

        double ingresos = movs.stream().filter(m -> m.getTipo().equalsIgnoreCase("INGRESO"))
                .mapToDouble(Movimiento::getMonto).sum();

        double gastos = movs.stream().filter(m -> m.getTipo().equalsIgnoreCase("GASTO"))
                .mapToDouble(Movimiento::getMonto).sum();

        Map<String, Double> gastosPorCat = movs.stream()
                .filter(m -> m.getTipo().equalsIgnoreCase("GASTO") && m.getCategoria() != null)
                .collect(Collectors.groupingBy(
                        m -> m.getCategoria().getNombre(),
                        Collectors.summingDouble(Movimiento::getMonto)
                ));

        return new ResumenMensual(ingresos, gastos, gastosPorCat);
    }

    public void configurarPresupuestoMensual(int anio, int mes, double monto) {
        presupuestoRepo.guardar(new PresupuestoMensual(anio, mes, monto));
    }

    public Optional<PresupuestoMensual> obtenerPresupuestoMensual(int anio, int mes) {
        return presupuestoRepo.obtenerPorMes(anio, mes);
    }
}
