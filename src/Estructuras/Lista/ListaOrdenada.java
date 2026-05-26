package Estructuras.Lista;

import Mascota.Mascota;

public class ListaOrdenada {
    /*
    Especificamos que el tipo de dato del NodoLista será un objeto de
    la clase Mascota.
    */
    private NodoLista<Mascota> frente;
    private int capacidad;

    //Creamos una lista vacía
    public ListaOrdenada(){
        frente = null;
        capacidad = 0;
    }

    //MÉTODOS DE ESTADO

    //Retorna true si la lista no tiene elementos
    public boolean isEmpty(){ return frente == null;}

    //Muestra la cantidad de mascotas en el historial
    public int getCapacidad(){ return capacidad; }

    //MÉTODOS PRINCIPALES
    public void agregarMascota(Mascota mascota){
        //Creamos una variable llamada "nuevoNodo" con el constructor de la clase "NodoLista"
        NodoLista<Mascota> nuevoNodo = new NodoLista<>(mascota);

        /*
          Los métodos como "compareToIgnoreCase" en este caso sirve para comparar dos cadenas de texto
          alfabéticamente ignorando si están en mayúsculas o minúsculas
          0: Si ambas cadenas son idénticas (ignorando mayúsculas/minúsculas).
          Un valor negativo (< 0): Si la primera cadena es lexicográficamente menor (va antes en el alfabeto) que la segunda.
          Un valor positivo (> 0): Si la primera cadena es lexicográficamente mayor (va después en el alfabeto) que la segunda.
        */

        //Caso 1: lista vacía o la nueva mascota va antes que la primera
        if (isEmpty() || mascota.getNombre().compareToIgnoreCase(frente.getDato().getNombre()) <= 0){
            nuevoNodo.setSiguiente(frente);
            frente = nuevoNodo;
        } else {
            //Caso 2: buscar la posición correcta en la lista
            NodoLista<Mascota> actual = frente;
            //actual.siguiente es diferente de nulo y nombre del actual.siguiente va antes o igual, alfabéticamente, que mascota.nombre
            while (actual.getSiguiente() != null && actual.getSiguiente().getDato().getNombre().compareToIgnoreCase(mascota.getNombre()) <= 0)
                actual = actual.getSiguiente();
            nuevoNodo.setSiguiente(actual.getSiguiente());
            actual.setSiguiente(nuevoNodo);
        }
        capacidad++;
    }

    //Visualización del historial de todas las mascotas en orden alfabético.
    public void mostrar(){
        if (isEmpty()){
            System.out.println("El historial está vacío...");
            return;
        }
        NodoLista<Mascota> actual = frente;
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
        NodoLista<Mascota> actual = frente;
        var i = 0;
        while (actual != null){
            arreglo[i++] = actual.getDato();
            actual = actual.getSiguiente();
        }
        return arreglo;
    }
}
