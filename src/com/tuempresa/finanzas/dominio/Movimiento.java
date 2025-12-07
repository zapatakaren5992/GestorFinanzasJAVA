package com.tuempresa.finanzas.dominio;

import java.time.LocalDate;

public class Movimiento {
    private Long id;
    private String tipo; // INGRESO o GASTO
    private double monto;
    private LocalDate fecha;
    private String descripcion;
    private CategoriaGasto categoria;

    public Movimiento(String tipo, double monto, LocalDate fecha, CategoriaGasto categoria, String descripcion) {
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = fecha;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTipo() { return tipo; }
    public double getMonto() { return monto; }
    public LocalDate getFecha() { return fecha; }
    public String getDescripcion() { return descripcion; }
    public CategoriaGasto getCategoria() { return categoria; }
}
