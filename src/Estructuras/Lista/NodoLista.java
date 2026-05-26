package Estructuras.Lista;

public class NodoLista<T> {
    private T dato;
    private NodoLista<T> siguiente;

    /*
    Creamos un nodo con el dato proporcionado y con sucesor
    referenciando a null por ser el primero de la lista.
    */
    public NodoLista(T dato){
        this.dato = dato;
        this.siguiente = null;
    }

    //Getters y Setters

    public T getDato() { return dato; }
    public NodoLista<T> getSiguiente() { return siguiente; }

    public void setDato(T dato) { this.dato = dato; }
    public void setSiguiente(NodoLista<T> siguiente) { this.siguiente = siguiente; }
}