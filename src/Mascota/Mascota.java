package Mascota;

import java.time.*;
import java.time.format.DateTimeFormatter;

public abstract class Mascota {

    //Usamos atributos protegidos para que sean accesibles únicamente a sus subclases.
    protected String nombre, especie, titular, tipoServicio;
    protected LocalTime horaDeLlegada;

    //Define el formato que llevará la hora, en este caso 12:00.
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    //Métodos constructor utilizado para las subclases.
    public Mascota(String nombre, String especie, String titular, LocalTime horaDeLlegada){
        this.nombre = nombre;
        this.especie = especie;
        this.titular = titular;
        this.horaDeLlegada = horaDeLlegada;
    }

    //Métodos abstractos

    //Retorna el tipo de servicio que se le dará a la mascota, si GENERAL O EMERGENCIA.
    public abstract String getTipoServicio();

    /*
    Retorna el nivel numérico de la prioridad en la mascota,
    mientras menor sea el valor, mayor prioridad.
    */
    public abstract int getPrioridad();


    //Métodos getters

    public String getNombre(){ return nombre; }
    public String getEspecie(){ return especie; }
    public String getTitular(){ return titular; }
    public LocalTime getHoraDeLlegada(){ return horaDeLlegada; }


    //Otros métodos

    /*
    Usamos el "String.format" para tener un orden en cuestión de la cantidad de caracteres
    que se imprimirán en pantalla con el formato de "%-15s", que nos especifica que se aceptarán
    únicamente 15 caracteres agrupados a la izquierda.
    */
    @Override
    public String toString() {
        return String.format("Mascota: %-15s // Especie: %-15s // Dueño: %-15s // Servicio: %-15s // Llegada: %s",
                nombre, especie, titular, getTipoServicio(), horaDeLlegada.format(FORMATO_HORA));
    }

    /*
    Serializa la mascota a una línea de texto para guardarla en un archivo.
    */
    public String toFileString(){
        return nombre + "," + especie + "," + titular + "," + getTipoServicio() + "," + horaDeLlegada.toString();
    }
}
