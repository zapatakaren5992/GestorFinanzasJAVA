package com.tuempresa.finanzas.dominio;

public class CategoriaGasto {
    private Long id;
    private String nombre;
    private String tipo; // FIJO o VARIABLE

    public CategoriaGasto(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
}
