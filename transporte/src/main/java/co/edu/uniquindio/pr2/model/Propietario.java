package co.edu.uniquindio.pr2.model;

import java.util.ArrayList;
import java.util.List;

public class Propietario {
    private String nombre;
    private int edad;
    private final List<Vehiculo> vehiculos = new ArrayList<>();

    public Propietario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public List<Vehiculo> getVehiculos() { return vehiculos; }
}
