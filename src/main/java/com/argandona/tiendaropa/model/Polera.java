package com.argandona.tiendaropa.model;

import java.util.List;

public class Polera extends Prenda {
    public static final List<String> TALLAS = List.of("S", "M", "L", "XL");

    private boolean esMangaLarga;
    private String talla;

    public Polera(long id, boolean esDeTemporada, String descripcion, int stock, double precio,
                  boolean esMangaLarga, String talla) {
        super(id, esDeTemporada, descripcion, stock, precio);
        this.setEsMangaLarga(esMangaLarga);
        this.setTalla(talla);
    }

    @Override
    public String toString() {
        return "Polera{" +
                "esMangaLarga=" + esMangaLarga +
                ", talla='" + talla + '\'' +
                '}' + super.toString();
    }

    public boolean isEsMangaLarga() {
        return esMangaLarga;
    }

    public void setEsMangaLarga(boolean esMangaLarga) {
        this.esMangaLarga = esMangaLarga;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        if (talla == null || !TALLAS.contains(talla)) {
            throw new IllegalArgumentException("Talla inválida. Debe ser una de: " + TALLAS);
        }
        this.talla = talla;
    }
}