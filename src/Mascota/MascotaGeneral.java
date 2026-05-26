package Mascota;

import java.time.LocalTime;

public class MascotaGeneral extends Mascota {
    /*
    Sin parámetros.
    Todos ya fueron declarados en la clase abstracta "Mascota".
    */

    //Métodos constructores de la clase Mascota General.
    public MascotaGeneral(String nombre, String especie, String titular, LocalTime horaDeLlegada){
        super(nombre, especie, titular, horaDeLlegada);
        this.tipoServicio = "GENERAL";
    }

    //implementación de los métodos abstracta de la clase "Mascota".
    @Override
    public String getTipoServicio() { return "GENERAL"; }

    //Retorna 2 por ser prioridad baja. Se atiende después de las emergencias.
    @Override
    public int getPrioridad() { return 2; }

    /*
    Sobreescribimos el toString() concatenando el prefijo [!] para
    indicar de manera visual que es de EMERGENCIA.
    */
    @Override
    public String toString() {
        return super.toString();
    }
}
