/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.pilas;

/**
 * Representa un nodo genérico dentro de una estructura de datos Pila.
 * Almacena el dato y la referencia al nodo que se encuentra debajo en la pila.
 *
 * @param <T> Tipo de dato almacenado en el nodo.
 * @author Monserrath Castro Hernandez
 */
public class Nodo<T> {

    private T dato;
    private Nodo<T> siguiente;

    /**
     * Constructor que inicializa el nodo con un dato y apunta siguiente a null.
     *
     * @param dato Elemento que almacenará el nodo.
     */
    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}