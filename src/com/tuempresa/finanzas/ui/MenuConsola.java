package com.tuempresa.finanzas.ui;

import com.tuempresa.finanzas.servicio.FinanzasService;
import com.tuempresa.finanzas.dominio.CategoriaGasto;
import com.tuempresa.finanzas.dominio.ResumenMensual;
import java.time.LocalDate;
import java.util.Scanner;

public class MenuConsola {
    private final FinanzasService service;
    private final Scanner sc = new Scanner(System.in);

    public MenuConsola(FinanzasService service) {
        this.service = service;
    }

    public void iniciar() {
        while (true) {
            System.out.println("\n=== Gestor de Finanzas Personales ===");
            System.out.println("1. Registrar categoría");
            System.out.println("2. Registrar movimiento (ingreso/gasto)");
            System.out.println("3. Listar movimientos de un mes");
            System.out.println("4. Ver resumen de un mes");
            System.out.println("5. Configurar presupuesto mensual");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            String opcion = sc.nextLine();
            switch (opcion) {
                case "1" -> registrarCategoria();
                case "2" -> registrarMovimiento();
                case "3" -> listarMovimientos();
                case "4" -> verResumen();
                case "5" -> configurarPresupuesto();
                case "0" -> { System.out.println("Adiós!"); return; }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    private void registrarCategoria() {
        System.out.print("Nombre de la categoría: ");
        String nombre = sc.nextLine();
        System.out.print("Tipo (FIJO/VARIABLE): ");
        String tipo = sc.nextLine();
        service.registrarCategoria(nombre, tipo);
        System.out.println("Categoría registrada.");
    }

    private void registrarMovimiento() {
        System.out.print("Tipo (INGRESO/GASTO): ");
        String tipo = sc.nextLine();
        System.out.print("Monto: ");
        double monto = Double.parseDouble(sc.nextLine());
        System.out.print("Fecha (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());
        System.out.print("Descripción: ");
        String desc = sc.nextLine();

        System.out.print("Id de categoría (o ENTER si no aplica): ");
        String catInput = sc.nextLine();
        CategoriaGasto cat = null;

        if (!catInput.isBlank()) {
            cat = service.buscarCategoriaPorId(Long.parseLong(catInput));
        }

        service.registrarMovimiento(tipo, monto, fecha, cat, desc);
        System.out.println("Movimiento registrado.");
    }

    private void listarMovimientos() {
        System.out.print("Año: ");
        int anio = Integer.parseInt(sc.nextLine());
        System.out.print("Mes (1-12): ");
        int mes = Integer.parseInt(sc.nextLine());

        var movs = service.listarMovimientosDeMes(anio, mes);
        System.out.println("--- Movimientos ---");
        movs.forEach(m ->
                System.out.println(
                        m.getFecha() + " | " +
                                m.getTipo() + " | " +
                                m.getMonto() + " | " +
                                (m.getCategoria() != null ? m.getCategoria().getNombre() : "-") +
                                " | " + m.getDescripcion()
                )
        );
    }

    private void verResumen() {
        System.out.print("Año: ");
        int anio = Integer.parseInt(sc.nextLine());
        System.out.print("Mes: ");
        int mes = Integer.parseInt(sc.nextLine());

        ResumenMensual r = service.obtenerResumenMensual(anio, mes);
        System.out.println("--- Resumen ---");
        System.out.println("Ingresos: " + r.getTotalIngresos());
        System.out.println("Gastos: " + r.getTotalGastos());
        System.out.println("Saldo: " + r.getSaldo());
        System.out.println("Gastos por categoría: " + r.getGastosPorCategoria());
    }

    private void configurarPresupuesto() {
        System.out.print("Año: ");
        int anio = Integer.parseInt(sc.nextLine());
        System.out.print("Mes: ");
        int mes = Integer.parseInt(sc.nextLine());
        System.out.print("Monto: ");
        double monto = Double.parseDouble(sc.nextLine());

        service.configurarPresupuestoMensual(anio, mes, monto);
        System.out.println("Presupuesto guardado.");
    }
}
