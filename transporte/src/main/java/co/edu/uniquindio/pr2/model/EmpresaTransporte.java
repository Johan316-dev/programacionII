package co.edu.uniquindio.pr2.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmpresaTransporte {
    private String nombre;
    private final List<Propietario> listaPropietarios = new ArrayList<>();

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<Propietario> getListaPropietarios() { return listaPropietarios; }

    //metodos

    public int contarPropietarios() { return listaPropietarios.size(); }

    public double obtenerPromedioEdad() {
        if (listaPropietarios.isEmpty()) return 0.0;
        return listaPropietarios.stream().mapToInt(Propietario::getEdad).average().orElse(0.0);
    }

    public long contarVehiculosCarga() {
        return listaPropietarios.stream()
                .flatMap(p -> p.getVehiculos().stream())
                .filter(v -> v instanceof VehiculoCarga)
                .count();
    }

    public long contarVehiculosPasajero() {
        return listaPropietarios.stream()
                .flatMap(p -> p.getVehiculos().stream())
                .filter(v -> v instanceof VehiculoPasajero)
                .count();
    }

    public List<String> obtenerPlacasVehiculosCarga() {
        return listaPropietarios.stream()
                .flatMap(p -> p.getVehiculos().stream())
                .filter(v -> v instanceof VehiculoCarga)
                .map(Vehiculo::getPlaca)
                .collect(Collectors.toList());
    }

    public List<String> obtenerPlacasBuses() {
        return listaPropietarios.stream()
                .flatMap(p -> p.getVehiculos().stream())
                .filter(v -> v instanceof VehiculoPasajero)
                .map(Vehiculo::getPlaca)
                .collect(Collectors.toList());
    }

    public int obtenerPasajerosPorPlaca(String placa) {
        return listaPropietarios.stream()
                .flatMap(p -> p.getVehiculos().stream())
                .filter(v -> v instanceof VehiculoPasajero && v.getPlaca().equalsIgnoreCase(placa))
                .map(v -> ((VehiculoPasajero) v).getNumeroMaximoPasajeros())
                .findFirst()
                .orElse(0);
    }

    public List<Propietario> obtenerPropietariosPorPeso(double pesoMinimoToneladas) {
        return listaPropietarios.stream()
                .filter(p -> p.getVehiculos().stream().anyMatch(v -> v instanceof VehiculoCarga
                        && ((VehiculoCarga) v).getCapacidadCarga() > pesoMinimoToneladas))
                .collect(Collectors.toList());
    }

    public long obtenerCantidadPropietariosMayoresDe40() {
        return listaPropietarios.stream().filter(p -> p.getEdad() > 40).count();
    }

    // total pasajeros del día, suma de los vehiculos de pasajeros registrados
    public int calcularTotalPasajerosDia() {
        return listaPropietarios.stream()
                .flatMap(p -> p.getVehiculos().stream())
                .filter(v -> v instanceof VehiculoPasajero)
                .mapToInt(v -> ((VehiculoPasajero) v).getNumeroMaximoPasajeros())
                .sum();
    }
}
