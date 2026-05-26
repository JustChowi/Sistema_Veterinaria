package APP;

import Gestor.GestorTurnos;
import Mascota.*;

import java.time.LocalTime;
import java.util.Scanner;

public class AppVeterinaria {
    private static final Scanner captura = new Scanner(System.in);
    private static final GestorTurnos gestor = new GestorTurnos();

    public static void agregarTurno(){
        var campoValido = false;
        LocalTime ahora = LocalTime.now();
        Mascota mascota;

        System.out.println("\nREGISTRAR NUEVO TURNO");

        while (!campoValido) {
            try {
                System.out.print("Nombre de la mascota: ");
                var nombre = captura.nextLine().strip();

                System.out.print("Especie: ");
                var especie = captura.nextLine().strip();

                System.out.print("Nombre del titular: ");
                var titular = captura.nextLine().strip();

                if (nombre.isEmpty() || titular.isEmpty() || especie.isEmpty()) {
                    throw new IllegalArgumentException("No puedes tener un campo vacío.");
                }

                System.out.print("""
                    \n
                    |------------------------------------|
                    |          Tipo de Servicio          |
                    |------------------------------------|
                    | 1. Consulta General                |
                    | 2. Emergencia                      |
                    |------------------------------------|
                    """);
                System.out.print("Ingrese una opción: ");
                var servicio = Integer.parseInt(captura.nextLine().strip());

                if (servicio != 1 && servicio != 2) {
                    throw new IllegalArgumentException("El tipo de servicio debe ser 1 o 2.");
                }

                if (servicio == 2)
                    mascota = new MascotaEmergencia(nombre, especie, titular, ahora);
                else
                    mascota = new MascotaGeneral(nombre, especie, titular, ahora);

                gestor.agregarTurno(mascota);
                campoValido = true;

            } catch (NumberFormatException e) {
                System.err.println("|[!] Error| El tipo de servicio debe ser un número entero.");
                System.out.println("Por favor, intenta de nuevo.\n");
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
                System.out.println("Por favor, intenta de nuevo.\n");
            }
        }
    }

    public static void atenderSiguiente(){
        System.out.println("ATENDER A SIGUIENTE PACIENTE");
        gestor.atenderSiguiente();
    }

    public static void cancelarTurno(){
        var campoValido = false;

        System.out.println("CANCELAR TURNO");

        while (!campoValido){
            try {

                gestor.mostrarCola();

                System.out.print("Nombre del paciente: ");
                var nombre = captura.nextLine().strip();

                if (nombre.isEmpty())
                    throw new IllegalArgumentException("No puedes tener el campo vacío");

                gestor.cancelarTurno(nombre);

                campoValido = true;

            } catch (IllegalArgumentException e){
                System.err.println("Error: " + e.getMessage());
                System.out.println("Por favor, intenta de nuevo.\n");
            }
        }

    }

    public static void mostrarMenu() {
        System.out.println("""
            |---------------------------------|
            |              MENU               |
            |---------------------------------|
            | 1. Agregar turno                |
            | 2. Atender siguiente paciente   |
            | 3. Cancelar turno               |
            | 4. Ver fila de espera           |
            | 5. Ver historial de atendidos   |
            | 6. Salir                        |
            |---------------------------------|
            """);
    }

    public static void menu(int opcion){

        switch (opcion){
            case 1 -> agregarTurno();
            case 2 -> atenderSiguiente();
            case 3 -> cancelarTurno();
            case 4 -> gestor.mostrarCola();
            case 5 -> gestor.mostrarHistorial();
            case 6 -> System.out.println("Cerrando programa...");
            default -> System.err.println("|[!] Error| Intente de nuevo.");
        }
    }

    public static void main(String[] args){
        int opcion = 0;

        do {
         mostrarMenu();
            System.out.print("Ingrese una opción: ");
            try {
                opcion = Integer.parseInt(captura.nextLine().strip());
                menu(opcion);
            } catch (NumberFormatException e) {
                System.err.println("|[!] Error| Ingrese únicamente un número.");
                opcion = 0;
            }
        } while (opcion != 6 );

        captura.close();
    }
}
