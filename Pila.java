/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.pilas;

/**
 * Implementación dinámica de una Pila (Stack) bajo la política LIFO
 * (Last In, First Out - Último en entrar, primero en salir).
 *
 * @param <T> Tipo de elementos que almacenará la pila.
 * @author Monserrath Castro Hernandez
 */
public class Pila<T> {

    private Nodo<T> tope;   // Referencia al elemento en la cima (único punto de acceso)
    private int tamano;     // Contador de elementos apilados

    /**
     * Constructor que inicializa una pila vacía.
     */
    public Pila() {
        this.tope = null;
        this.tamano = 0;
    }

    /**
     * Agrega un nuevo elemento en el tope de la pila (push).
     *
     * @param valor Elemento a apilar.
     */
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(tope); // El nuevo nodo apunta al antiguo tope
        tope = nuevo;             // Y se convierte en el nuevo tope
        tamano++;
    }

    /**
     * Retira y devuelve el elemento ubicado en el tope de la pila (pop).
     *
     * @return El elemento que estaba en la cima.
     * @throws IllegalStateException Si la pila está vacía.
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        T valor = tope.getDato();
        tope = tope.getSiguiente(); // El elemento de abajo pasa a ser el nuevo tope
        tamano--;
        return valor;
    }

    /**
     * Consulta el elemento ubicado en el tope sin retirarlo (peek).
     *
     * @return El elemento en la cima de la pila.
     * @throws IllegalStateException Si la pila está vacía.
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        return tope.getDato();
    }

    /**
     * Indica si la pila no contiene elementos.
     *
     * @return true si está vacía, false en caso contrario.
     */
    public boolean isEmpty() {
        return tope == null;
    }

    /**
     * Devuelve la cantidad de elementos almacenados en la pila.
     *
     * @return Número entero con el tamaño de la pila.
     */
    public int size() {
        return tamano;
    }

    /**
     * Imprime el estado visual de la pila desde el tope hacia abajo.
     */
    public void mostrarEstado() {
        if (isEmpty()) {
            System.out.println("Pila vacía.");
            return;
        }
        System.out.print("Tope -> ");
        Nodo<T> actual = tope;
        while (actual != null) {
            System.out.print("[" + actual.getDato() + "]");
            if (actual.getSiguiente() != null) {
                System.out.print(" -> ");
            }
            actual = actual.getSiguiente();
        }
        System.out.println(" (Tamaño: " + tamano + ")");
    }
}