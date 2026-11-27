package io.github.jorgigonzaleza_code.proyectoinventario.model;

public class Resortes extends Material{
    public static final String TIPO = "Resorte";
    private String tipoResorte;
    private String colorResorte;
    private double resistencia;
    private double largoResorte;

    public Resortes(int id, String nombreMaterial, int stock, double valorUnitario, String tipoResorte, String colorResorte, double resistencia, double largoResorte) {
        super(id, nombreMaterial, stock, valorUnitario);
        this.tipoResorte = tipoResorte;
        this.colorResorte = colorResorte;
        this.resistencia = resistencia;
        this.largoResorte = largoResorte;
    }

    public String getTipoResorte() {
        return tipoResorte;
    }

    public void setTipoResorte(String tipoResorte) {
        this.tipoResorte = tipoResorte;
    }

    public String getColorResorte() {
        return colorResorte;
    }

    public void setColorResorte(String colorResorte) {
        this.colorResorte = colorResorte;
    }

    public double getResistencia() {
        return resistencia;
    }

    public void setResistencia(double resistencia) {
        this.resistencia = resistencia;
    }

    public double getLargoResorte() {
        return largoResorte;
    }

    public void setLargoResorte(double largoResorte) {
        this.largoResorte = largoResorte;
    }


    @Override
    public String getTipo() {
        return "";
    }

    @Override
    public double calcularValorFinal() {
        return 0;
    }
}
