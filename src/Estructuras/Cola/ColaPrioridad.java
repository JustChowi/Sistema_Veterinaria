package Estructuras.Cola;

import Mascota.Mascota;

public class ColaPrioridad {
    /*
    Especificamos que el tipo de dato del NodoCola será un objeto de
    la clase Mascota.
    */
    private NodoCola<Mascota> frente, fin;
    private int capacidad;

    //Define el tamaño que tendrá la cola y la declaramos con static para que no se creen copias innecesarias
    private static final int CAPACIDAD_MAXIMA = 20;

    //Creamos una cola vacía
    public ColaPrioridad(){
        frente = null;
        fin = null;
        capacidad = 0;
    }

    //MÉTODOS DE ESTADO
    public boolean isEmpty(){ return capacidad == 0; }

    public boolean isFull(){ return capacidad >= CAPACIDAD_MAXIMA; }

    public int getCapacidad(){ return capacidad; }

    //MÉTODOS PRINCIPALES
    public boolean insertarMascota (Mascota mascota){
        //Verificamos que la cola no esté llena, en caso de que lo esté, retorna false.
        if (isFull())
            return false;

        NodoCola<Mascota> nuevoNodo = new NodoCola<>(mascota);

        if (isEmpty()){
            frente = nuevoNodo;
            fin = nuevoNodo;
        } else if (mascota.getPrioridad() == 1){
            NodoCola<Mascota> actual = frente;
            NodoCola<Mascota> anterior = null;

            while (actual != null && actual.getDato().getPrioridad() == 1){
                anterior = actual;
                actual = actual.getSiguiente();
            }

            if (anterior == null){
                nuevoNodo.setSiguiente(frente);
                frente = nuevoNodo;
            } else {
                nuevoNodo.setSiguiente(actual);
                anterior.setSiguiente(nuevoNodo);
                if (actual == null)
                    fin = nuevoNodo;
            }
        } else {
            fin.setSiguiente(nuevoNodo);
            fin = nuevoNodo;
        }
        capacidad++;
        return true;
    }

    //Elimina y retorna la mascota al frente de la cola
    public Mascota eliminarMascota(){
        if (isEmpty())
            return null;
        Mascota mascota = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null)
            fin = null;
        capacidad--;
        return mascota;
    }

    //Cancela el turno de la mascota con el nombre proporcionado.
    /*
    El metodo recibe el nombre de la mascota que desea cancelar y lo busca por toda la
    cola, una vez que lo encuentra lo elimina; regresa true si se canceló o false si no
    lo encontró
    */
    public boolean cancelar(String nombreMascota){
        if (isEmpty())
            return false;

        //Declaramos las variables actual y anterior como variables auxiliares de tipo NodoCola
        NodoCola<Mascota> actual = frente;
        NodoCola<Mascota> anterior = null;

        while (actual != null){
            /*
            El metodo equalsIgnoreCase() es similar al equal únicamente en que este
            compara el texto sin importar letras mayúsculas.
            */
            if(actual.getDato().getNombre().equalsIgnoreCase(nombreMascota)){
                if (anterior == null)
                    //La mascota está en la posición del frente
                    frente = actual.getSiguiente();
                else
                    /*
                    Anterior hace referencia al siguiente del actual y se pierde la referencia
                    del actual.
                    Es como si el anterior ignora al que está frente a él y le habla al que está frente
                    al del actual.
                    */
                    anterior.setSiguiente(actual.getSiguiente());
                if (actual.getSiguiente() == null)
                    //La mascota está en la posicion del fin
                    fin = anterior;
                capacidad--;
                return true;
            }
            //Recorrido de la cola hasta entrar al if
            anterior = actual;
            actual = actual.getSiguiente();
        }
        return false;
    }

    //Visualización de los pacientes en espera en orden de atención.
    public void mostrar(){
        if (isEmpty()){
            System.out.println(" (La cola de espera está vacía)");
            return;
        }

        NodoCola<Mascota> actual = frente;
        var posicion = 1;

        while (actual != null){
            System.out.println(" " + posicion + ". " + actual.getDato());
            actual = actual.getSiguiente();
            posicion++;
        }
    }

    /*
    Este tipo de métodos nos sirve para convertir el historial en un arreglo para que sea más fácil
    guardarlo en un archivo.
    */
    public Mascota[] toArray(){
        Mascota[] arreglo = new Mascota[capacidad];
        NodoCola<Mascota> actual = frente;
        var i = 0;
        while (actual != null){
            arreglo[i++] = actual.getDato();
            actual = actual.getSiguiente();
        }
        return arreglo;
    }


}

