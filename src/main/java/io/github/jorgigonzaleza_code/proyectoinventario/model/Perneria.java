package io.github.jorgigonzaleza_code.proyectoinventario.model;

public class Perneria extends Material{
    public static final String TIPO = "Perneria";
    private String tipoPerno;
    private String medidaPerno;

    public Perneria(int id, String nombreMaterial, int stock, double valorUnitario, String tipoPerno, String medidaPerno) {
        super(nombreMaterial, stock, valorUnitario);
        this.tipoPerno = tipoPerno;
        this.medidaPerno = medidaPerno;
    }

    public String getTipoPerno() {
        return tipoPerno;
    }

    public void setTipoPerno(String tipoPerno) {
        if (tipoPerno == null || tipoPerno.isBlank()) {
            throw new IllegalArgumentException("El tipo de perno no puede estar vacio");
        }
        this.tipoPerno = tipoPerno;
    }

    public String getMedidaPerno() {
        return medidaPerno;
    }

    public void setMedidaPerno(String medidaPerno) {
        if (medidaPerno == null || medidaPerno.isBlank()) {
            throw new IllegalArgumentException("La medida del perno no puede estar vacia");
        }
        this.medidaPerno = medidaPerno;
    }


    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularValorFinal() {
        double valorFinal = stock * valorUnitario;
        return valorFinal;
    }
}
