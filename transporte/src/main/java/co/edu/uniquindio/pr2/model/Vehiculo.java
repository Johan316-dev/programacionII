package co.edu.uniquindio.pr2.model;

public abstract class Vehiculo {
    private String placa;

    public Vehiculo(String placa) {
        this.placa = placa;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
}
