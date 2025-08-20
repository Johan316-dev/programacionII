package co.edu.uniquindio.pr2;

import co.edu.uniquindio.pr2.factory.ModelFactory;
import co.edu.uniquindio.pr2.model.*;

import java.util.List;
import java.util.Scanner;

public class MainTransporte {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ModelFactory modelFactory = ModelFactory.getInstance();
        EmpresaTransporte empresa = modelFactory.getEmpresaTransporte();
        empresa.setNombre("Empresa transporte");

        // inicializar datos ejercicio 1
        inicializarDatos(empresa);

        System.out.println("=== Empresa de Transporte: " + empresa.getNombre() + " ===");
        System.out.println("Propietarios: " + empresa.contarPropietarios());
        System.out.println("Promedio de edad: " + empresa.obtenerPromedioEdad());
        System.out.println("Total vehículos de carga: " + empresa.contarVehiculosCarga());
        System.out.println("Total vehículos de pasajeros: " + empresa.contarVehiculosPasajero());
        System.out.println("Placas vehículos de carga: " + String.join(", ", empresa.obtenerPlacasVehiculosCarga()));
        System.out.println("Placas buses: " + String.join(", ", empresa.obtenerPlacasBuses()));

        // para crear el propietario y vehiculo de carga ejercicio 2
        System.out.println("\n   Crear Propietario y Vehiculo de Carga   ");
        crearPropietarioConVehiculoCargaPorConsola(sc, empresa);

        // pasajeros por placa y total del día
        System.out.println("\n--- Pasajeros por placa y total del día ---");
        System.out.print("Consulta pasajeros por placa de bus: ");
        String placaConsulta = sc.nextLine().trim();
        int pasajeros = empresa.obtenerPasajerosPorPlaca(placaConsulta);
        if (pasajeros > 0) {
            System.out.println("El bus con placa " + placaConsulta + " transporta " + pasajeros + " pasajeros.");
        } else {
            System.out.println("No se encontró un vehículo de pasajeros con esa placa.");
        }
        int totalDia = empresa.calcularTotalPasajerosDia();
        System.out.println("Total de pasajeros transportados en el día (todos los buses): " + totalDia);

        //filtrar propietarios por peso de vehículos de carga ejercicio 1 segunda parte
        System.out.print("\nIngrese un valor de peso (toneladas) para filtrar propietarios: ");
        double pesoFiltro = leerDouble(sc);
        List<Propietario> propietariosFiltrados = empresa.obtenerPropietariosPorPeso(pesoFiltro);
        if (propietariosFiltrados.isEmpty()) {
            System.out.println("No hay propietarios con vehículos de carga que superen " + pesoFiltro + " toneladas.");
        } else {
            System.out.println("Propietarios con vehículos de carga mayores a " + pesoFiltro + " toneladas:");
            for (Propietario p : propietariosFiltrados) {
                System.out.println("- " + p.getNombre() + " (" + p.getEdad() + " años)");
            }
        }

        //consultar pasajeros de un bus por placa ejercicio 2 segunda parte
        System.out.print("\nIngrese la placa de un bus para ver cuántos pasajeros transporta: ");
        String placaBus = sc.nextLine().trim();
        int pasajerosBus = empresa.obtenerPasajerosPorPlaca(placaBus);
        System.out.println("El bus con placa " + placaBus + " transporta " + pasajerosBus + " pasajeros.");

        //numero de propietarios mayores de 40 ejercicio 3 segunda parte
        long mayores40 = empresa.obtenerCantidadPropietariosMayoresDe40();
        System.out.println("\nNúmero de propietarios mayores de 40 años: " + mayores40);
    }

    private static void inicializarDatos(EmpresaTransporte empresa) {
        Propietario p1 = new Propietario("Carlos", 45);
        Propietario p2 = new Propietario("Ana", 30);
        Propietario p3 = new Propietario("Luis", 50);

        VehiculoCarga v1 = new VehiculoCarga("AAA111", 8.0);
        VehiculoPasajero bus1 = new VehiculoPasajero("BBB222", 30);
        VehiculoPasajero bus2 = new VehiculoPasajero("CCC333", 25);
        VehiculoPasajero bus3 = new VehiculoPasajero("DDD444", 40);

        p1.getVehiculos().add(v1);
        p2.getVehiculos().add(bus1);
        p2.getVehiculos().add(bus2);
        p3.getVehiculos().add(bus3);

        empresa.getListaPropietarios().add(p1);
        empresa.getListaPropietarios().add(p2);
        empresa.getListaPropietarios().add(p3);
    }

    private static void crearPropietarioConVehiculoCargaPorConsola(Scanner sc, EmpresaTransporte empresa) {
        System.out.print("Nombre del propietario: ");
        String nombre = sc.nextLine().trim();

        System.out.print("Edad del propietario: ");
        int edad = leerEntero(sc);

        System.out.print("Placa del vehículo de carga: ");
        String placa = sc.nextLine().trim();

        System.out.print("Capacidad (toneladas) del vehículo de carga: ");
        double capacidad = leerDouble(sc);

        Propietario nuevo = new Propietario(nombre, edad);
        VehiculoCarga carga = new VehiculoCarga(placa, capacidad);
        nuevo.getVehiculos().add(carga);
        empresa.getListaPropietarios().add(nuevo);

        System.out.println("Se creó el propietario '" + nombre + "' con vehículo de carga placa " + placa + ".");
    }

    private static int leerEntero(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Intente de nuevo: ");
            }
        }
    }

    private static double leerDouble(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Intente de nuevo: ");
            }
        }
    }
}
