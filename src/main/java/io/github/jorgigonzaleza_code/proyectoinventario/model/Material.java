package io.github.jorgigonzaleza_code.proyectoinventario.model;

public abstract class Material {
    protected int id;
    protected String nombreMaterial;
    protected int stock;
    protected double valorUnitario;

    public Material(int id, String nombreMaterial, int stock, double valorUnitario) {
        this.id = id;
        this.nombreMaterial = nombreMaterial;
        this.stock = stock;
        this.valorUnitario = valorUnitario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreMaterial() {
        return nombreMaterial;
    }

    public void setNombreMaterial(String nombreMaterial) {
        this.nombreMaterial = nombreMaterial;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public abstract String getTipo();

    public abstract double calcularValorFinal();


}
