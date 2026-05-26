package Gestor;

import Estructuras.Cola.ColaPrioridad;
import Estructuras.Lista.ListaOrdenada;
import Mascota.*;

import java.io.*;
import java.time.LocalTime;

/*
La clase GestorTurnos es la clase central del sistema. Gestiona la cola de espera y el hisotrial
de pacientes, y coordina todas las operaciones del flujo de atención.
*/

public class GestorTurnos {
    private final ColaPrioridad colaEspera;
    private final ListaOrdenada historial;

    //Rutas de los archivos de persistencia
    private static final String ARCHIVO_COLA = "cola_espera.txt";
    private static final String ARCHIVO_HISTORIAL = "historial.txt";

    /*
    Crea el gestor e intenta cargar datos previos desde los archivos.
    Si los archivos no existen, inicia con cola e historial vacío.
    */
    public GestorTurnos(){
        colaEspera = new ColaPrioridad();
        historial = new ListaOrdenada();
        cargarDatos();
    }



    //MÉTODOS PRINCIPALES

    /*
    Agrega una mascota a la cola de espera si hay capacidad.
    Después de insertar, persiste el estado actualizado en archivo.
    */
    public boolean agregarTurno(Mascota mascota){
        if (colaEspera.isFull()){
            System.out.println("CAPACIDAD MÁXIMA ALCANZADA (20 pacientes)");
            return false;
        }
        colaEspera.insertarMascota(mascota);
        System.out.println("\nTurno registrado: " + mascota.getNombre() + " (" + mascota.getTipoServicio() + ")");
        guardarDatos();
        return true;
    }

    /*
    Atiende a la siguiente mascota de la cola (la de mayor prioridad o, en igualdad,
    la primera en llegar). La mueve al historial.
    */
    public Mascota atenderSiguiente(){
        if (colaEspera.isEmpty()) {
            System.out.println(" No hay pacientes en espera.");
            return null;
        }

        Mascota mascota = colaEspera.eliminarMascota();

        historial.agregarMascota(mascota);
        System.out.println("Atendiendo a: " + mascota);
        guardarDatos();
        return mascota;

    }

    //Cancela el turno de una mascota buscándola por nombre en toda la cola.
    public boolean cancelarTurno(String nombreMascota){
        boolean cancelado = colaEspera.cancelar(nombreMascota);
        if (cancelado){
            System.out.println("Turno de -> " + nombreMascota + " / Cancelado.");
            guardarDatos();
        } else
            System.out.println("No se encontró ninguna mascota con nombre " + nombreMascota);
        return cancelado;
    }



    //MÉTODOS DE VISUALIZACIÓN

    //Muestra el historial de mascotas atendidas en orden alfabético
    public void mostrarCola(){
        System.out.println("Cola de Espera -> [" + colaEspera.getCapacidad() + "] / 20");
        colaEspera.mostrar();
    }

    //Muestra el historial de mascotas atendidas en orden alfabético.
    public void mostrarHistorial(){
        System.out.println("Historial de Pacientes Atendidos -> [" + historial.getCapacidad() + "]");
        historial.mostrar();
    }



    //MÉTODOS DE CONSULTA DE ESTADOS

    //Retorna true si la cola de espera no tiene pacientes.
    public boolean colaVacia(){ return colaEspera.isEmpty(); }

    //Retorna el número de pacientes actualmente en espera.
    public int getCapacidadCola(){ return colaEspera.getCapacidad(); }



    //MÉTODOS DE PERSISTENCIA

    /*
    Guarda el estado actual de la cola y el historial en sus respectivos archivos.
    Cada línea representa una mascota en formato de valores separados por comas (CSV):
    nombre, especie, titular, tipoServicio, horaDeLlegada
    */
    public void guardarDatos(){
        guardarColeccion(colaEspera.toArray(), ARCHIVO_COLA);
        guardarColeccion(historial.toArray(), ARCHIVO_HISTORIAL);
    }

    /*
    Escribe un arreglo de mascotas en un archivo de texto.

    Mascotas -> Arreglo de mascotas a guardar.
    Ruta -> Ruta del archivo destino
    */
    private void guardarColeccion(Mascota[] mascotas, String ruta){
        try (PrintWriter escritor = new PrintWriter(new FileWriter(ruta))){
            for (Mascota m: mascotas)
                escritor.println(m.toFileString());
        } catch (Exception e) {
            System.err.println("    |ERROR| No se pudo guardar en " + ruta + ": " + e.getMessage());
        }
    }

    /*
    Carga la cola de espera y el historial desde sus archivos si existen.
    Las líneas vacías o mal formateadas se ignoran silenciosamente.
    */
    private void cargarDatos(){
        cargarCola();
        cargarHistorial(); }

    //Carga mascotas del archivo de cola y las encola en orden.
    private void cargarCola() {
        File archivo = new File(ARCHIVO_COLA);
        if (!archivo.exists())
            return;

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))){
            String linea;
            while ((linea = lector.readLine()) != null){
                if (!linea.trim().isEmpty()){
                    Mascota m = parsearLinea(linea);
                    if (m != null)
                        colaEspera.insertarMascota(m);
                }
            }
        } catch (IOException e) {
            System.err.println("    |ERROR| No se pudo leer " + ARCHIVO_COLA + ": " + e.getMessage());
        }
    }

    //Carga mascotas del archivo historial y las inserta en la lista.
    private void cargarHistorial(){
        File archivo = new File(ARCHIVO_HISTORIAL);
        if ((!archivo.exists()))
            return;

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))){
            String linea;
            while ((linea = lector.readLine()) != null){
                if (!linea.trim().isEmpty()){
                    Mascota m = parsearLinea(linea);
                    if (m != null){
                        historial.agregarMascota(m);
                    }
                }
            }
        } catch (IOException e){
            System.err.println("    |ERROR| No se pudo leer " + ARCHIVO_HISTORIAL+ ": " + e.getMessage());
        }
    }

    /*
    Parsea una línea separada por comas y crea el objeto Mascota correspondiente.
    Formato esperado: nombre, especie, titular, tipoServicio, HH:MM:SS.
    */
    private Mascota parsearLinea(String linea){
        try {
            String[] partes = linea.split(",");
            if (partes.length < 5)
                return null;

            String nombre = partes[0].trim();
            String especie = partes[1].trim();
            String titular = partes[2].trim();
            String tipo = partes[3].trim();
            LocalTime hora = LocalTime.parse(partes[4].trim());

            if ("EMERGENCIA".equalsIgnoreCase(tipo))
                return new MascotaEmergencia(nombre, especie, titular, hora);
            else
                return new MascotaGeneral(nombre, especie, titular, hora);
        } catch (Exception e) {
            System.err.println("    |AVISO| linea ignorada (formato invalido): " + linea);
            return null;
        }
    }

}
