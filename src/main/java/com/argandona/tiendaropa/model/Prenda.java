package com.argandona.tiendaropa.model;

public abstract class Prenda {
    private long id;
    private boolean esDeTemporada;
    private String descripcion;
    private int stock;
    private double precio;

    @Override
    public String toString() {
        return "Prenda{" +
                "id=" + id +
                ", esDeTemporada=" + esDeTemporada +
                ", descripcion='" + descripcion + '\'' +
                ", stock=" + stock +
                ", precio=" + precio +
                '}';
    }

    public Prenda(long id, boolean esDeTemporada, String descripcion, int stock, double precio) {
        // Se usan los setters para que las validaciones se apliquen al construir el objeto
        this.setId(id);
        this.setEsDeTemporada(esDeTemporada);
        this.setDescripcion(descripcion);
        this.setStock(stock);
        this.setPrecio(precio);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        if (id < 0) {
            throw new IllegalArgumentException("El ID no puede ser negativo.");
        }
        this.id = id;
    }

    public boolean isEsDeTemporada() {
        return esDeTemporada;
    }

    public void setEsDeTemporada(boolean esDeTemporada) {
        this.esDeTemporada = esDeTemporada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        if (descripcion.trim().length() > 100) {
            throw new IllegalArgumentException("La descripción no puede superar los 100 caracteres.");
        }
        this.descripcion = descripcion.trim();
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        this.precio = precio;
    }
}
