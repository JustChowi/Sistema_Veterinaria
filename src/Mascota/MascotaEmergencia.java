package Mascota;

import java.time.LocalTime;

public class MascotaEmergencia extends Mascota {
    /*
    Sin parámetros.
    Todos ya fueron declarados en la clase abstracta "Mascota".
    */

    //Métodos constructores de la clase Mascota de Emergencia.
    public MascotaEmergencia(String nombre, String especie, String titular, LocalTime horaDeLlegada){
        super(nombre, especie, titular, horaDeLlegada);
        this.tipoServicio = "EMERGENCIA";
    }

    //implementación de los métodos abstracta de la clase "Mascota".
    @Override
    public String getTipoServicio() { return "EMERGENCIA"; }

    //Retorna 1 y es prioridad ALTA. Se atiende después de las emergencias.
    @Override
    public int getPrioridad() { return 1; }
}
