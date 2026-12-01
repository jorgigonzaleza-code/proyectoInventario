package io.github.jorgigonzaleza_code.proyectoinventario.model;

public abstract class Material {
    protected int id;
    protected String nombreMaterial;
    protected int stock;
    protected double valorUnitario;

    public Material(String nombreMaterial, int stock, double valorUnitario) {
        setNombreMaterial(nombreMaterial);
        setStock(stock);
        setValorUnitario(valorUnitario);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getNombreMaterial() {
        return nombreMaterial;
    }

    public void setNombreMaterial(String nombreMaterial) {
        if (nombreMaterial == null || nombreMaterial.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombreMaterial = nombreMaterial;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock <= 0) {
            throw new IllegalArgumentException("El stock ingresado debe ser mayor a cero");
        }
        this.stock = stock;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        if (valorUnitario <= 0) {
            throw new IllegalArgumentException("El valor unitario debe ser mayor a cero");
        }
        this.valorUnitario = valorUnitario;
    }

    public abstract String getTipo();

    public abstract double calcularValorFinal();


}
