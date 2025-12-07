package com.tuempresa.finanzas.app;

import com.tuempresa.finanzas.ui.MenuConsola;
import com.tuempresa.finanzas.servicio.FinanzasService;
import com.tuempresa.finanzas.repositorio.memoria.*;

public class FinanzasConsoleApp {
    public static void main(String[] args) {
        var catRepo = new CategoriaRepositoryInMemory();
        var movRepo = new MovimientoRepositoryInMemory();
        var presRepo = new PresupuestoRepositoryInMemory();

        var service = new FinanzasService(catRepo, movRepo, presRepo);
        var menu = new MenuConsola(service);
        menu.iniciar();
    }
}
