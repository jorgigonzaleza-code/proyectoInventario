package io.github.jorgigonzaleza_code.proyectoinventario.model;

public class Perneria extends Material{
    public static final String TIPO = "Perneria";
    private String tipoPerno;
    private String medidaPerno;

    public Perneria(int id, String nombreMaterial, int stock, double valorUnitario, String tipoPerno, String medidaPerno) {
        super(id, nombreMaterial, stock, valorUnitario);
        this.tipoPerno = tipoPerno;
        this.medidaPerno = medidaPerno;
    }

    public String getTipoPerno() {
        return tipoPerno;
    }

    public void setTipoPerno(String tipoPerno) {
        this.tipoPerno = tipoPerno;
    }

    public String getMedidaPerno() {
        return medidaPerno;
    }

    public void setMedidaPerno(String medidaPerno) {
        this.medidaPerno = medidaPerno;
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
