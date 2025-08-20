package co.edu.uniquindio.pr2.model;

public class VehiculoPasajero extends Vehiculo {
    private int numeroMaximoPasajeros;

    public VehiculoPasajero(String placa, int numeroMaximoPasajeros) {
        super(placa);
        this.numeroMaximoPasajeros = numeroMaximoPasajeros;
    }

    public int getNumeroMaximoPasajeros() { return numeroMaximoPasajeros; }
    public void setNumeroMaximoPasajeros(int numeroMaximoPasajeros) { this.numeroMaximoPasajeros = numeroMaximoPasajeros; }
}
