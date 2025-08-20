package co.edu.uniquindio.pr2.model;

public class VehiculoCarga extends Vehiculo {
    private double capacidadCarga; // en toneladas

    public VehiculoCarga(String placa, double capacidadCarga) {
        super(placa);
        this.capacidadCarga = capacidadCarga;
    }

    public double getCapacidadCarga() { return capacidadCarga; }
    public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }
}
