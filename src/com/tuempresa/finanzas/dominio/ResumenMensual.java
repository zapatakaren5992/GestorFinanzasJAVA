package com.tuempresa.finanzas.dominio;

import java.util.Map;

public class ResumenMensual {
    private double totalIngresos;
    private double totalGastos;
    private double saldo;
    private Map<String, Double> gastosPorCategoria;

    public ResumenMensual(double totalIngresos, double totalGastos, Map<String, Double> gastosPorCategoria) {
        this.totalIngresos = totalIngresos;
        this.totalGastos = totalGastos;
        this.saldo = totalIngresos - totalGastos;
        this.gastosPorCategoria = gastosPorCategoria;
    }

    public double getTotalIngresos() { return totalIngresos; }
    public double getTotalGastos() { return totalGastos; }
    public double getSaldo() { return saldo; }
    public Map<String, Double> getGastosPorCategoria() { return gastosPorCategoria; }
}
