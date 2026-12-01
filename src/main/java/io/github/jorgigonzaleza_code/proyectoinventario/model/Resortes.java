package io.github.jorgigonzaleza_code.proyectoinventario.model;

public class Resortes extends Material implements Compatible{
    public static final String TIPO = "Resorte";
    private String tipoResorte;
    private String colorResorte;
    private double resistencia;
    private double largoResorte;
    private boolean compatibilidad;

    public Resortes(String nombreMaterial, int stock, double valorUnitario, String tipoResorte, String colorResorte, double resistencia, double largoResorte, boolean compatibilidad) {
        super(nombreMaterial, stock, valorUnitario);
        setTipoResorte(tipoResorte);
        setColorResorte(colorResorte);
        setResistencia(resistencia);
        setLargoResorte(largoResorte);
        this.compatibilidad = compatibilidad;
    }

    public String getTipoResorte() {
        return tipoResorte;
    }

    public void setTipoResorte(String tipoResorte) {
        if (tipoResorte == null || tipoResorte.isBlank()) {
            throw new IllegalArgumentException("El tipo de resorte no puede estar vacio");
        }
        this.tipoResorte = tipoResorte;
    }

    public String getColorResorte() {
        return colorResorte;
    }

    public void setColorResorte(String colorResorte) {
        if (colorResorte == null || tipoResorte.isBlank()) {
            throw new IllegalArgumentException("El color del resorte no puede estar vacio");
        }
        this.colorResorte = colorResorte;
    }

    public double getResistencia() {
        return resistencia;
    }

    public void setResistencia(double resistencia) {
        if (resistencia <= 0) {
            throw new IllegalArgumentException("La resistencia no puede ser menor a cero");
        }
        this.resistencia = resistencia;
    }

    public double getLargoResorte() {
        return largoResorte;
    }

    public void setLargoResorte(double largoResorte) {
        if (largoResorte <= 0) {
            throw new IllegalArgumentException("El largo del resorte no puede ser menor a cero");
        }
        this.largoResorte = largoResorte;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularValorFinal() {
        return 0;
    }

    @Override
    public boolean isCompatibilidad() {
        return compatibilidad;
    }

    @Override
    public void setCompatibilidad(boolean compatibilidad) {
        this.compatibilidad = compatibilidad;
    }
}
