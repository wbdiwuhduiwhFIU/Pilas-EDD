/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uthh.edd.pilas;

/**
 * Clase de prueba que demuestra el funcionamiento LIFO de la Pila
 * mediante operaciones push, peek, pop y validación de estado vacío.
 *
 * @author Monserrath Castro Hernandez
 */
public class Main {

    public static void main(String[] args) {
        Pila<String> pila = new Pila<>();

        System.out.println("=== ESTADO INICIAL ===");
        pila.mostrarEstado();

        System.out.println("\n=== OPERACIONES PUSH (A, B, C) ===");
        System.out.println("push(\"A\")");
        pila.push("A");
        pila.mostrarEstado();

        System.out.println("push(\"B\")");
        pila.push("B");
        pila.mostrarEstado();

        System.out.println("push(\"C\")");
        pila.push("C");
        pila.mostrarEstado();

        System.out.println("\n=== OPERACIÓN PEEK ===");
        System.out.println("peek() -> " + pila.peek());
        pila.mostrarEstado();

        System.out.println("\n=== OPERACIONES POP (ORDEN LIFO: ÚLTIMO EN ENTRAR, PRIMERO EN SALIR) ===");
        System.out.println("pop() -> sale: " + pila.pop());
        pila.mostrarEstado();

        System.out.println("pop() -> sale: " + pila.pop());
        pila.mostrarEstado();

        System.out.println("pop() -> sale: " + pila.pop());
        pila.mostrarEstado();

        System.out.println("\n=== VALIDACIÓN DE PILA VACÍA ===");
        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println("IllegalStateException: " + e.getMessage());
        }
    }
}
