package com.argandona.tiendaropa.model;

import java.util.List;

public class Pantalon extends Prenda {
    public static final List<String> CORTES = List.of("Slim", "Regular", "Holgado");

    private boolean tieneBolsillos;
    private String corte;

    public Pantalon(long id, boolean esDeTemporada, String descripcion, int stock, double precio,
                    boolean tieneBolsillos, String corte) {
        super(id, esDeTemporada, descripcion, stock, precio);
        this.setTieneBolsillos(tieneBolsillos);
        this.setCorte(corte);
    }

    @Override
    public String toString() {
        return "Pantalon{" +
                "tieneBolsillos=" + tieneBolsillos +
                ", corte='" + corte + '\'' +
                '}' + super.toString();
    }

    public boolean isTieneBolsillos() {
        return tieneBolsillos;
    }

    public void setTieneBolsillos(boolean tieneBolsillos) {
        this.tieneBolsillos = tieneBolsillos;
    }

    public String getCorte() {
        return corte;
    }

    public void setCorte(String corte) {
        if (corte == null || !CORTES.contains(corte)) {
            throw new IllegalArgumentException("Corte inválido. Debe ser uno de: " + CORTES);
        }
        this.corte = corte;
    }
}