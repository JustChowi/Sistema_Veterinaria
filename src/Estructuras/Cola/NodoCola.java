package Estructuras.Cola;

public class NodoCola<T> {
    private T dato;
    private NodoCola<T> siguiente;

    /*
    Creamos un nodo con el dato proporcionado y con sucesor
    referenciando a null por ser el primero de la lista.
    */
    public NodoCola(T dato){
        this.dato = dato;
        this.siguiente = null;
    }

    //Getters y Setters

    public T getDato() { return dato; }
    public NodoCola<T> getSiguiente() { return siguiente; }

    public void setDato(T dato) { this.dato = dato; }
    public void setSiguiente(NodoCola<T> siguiente) { this.siguiente = siguiente; }
}
