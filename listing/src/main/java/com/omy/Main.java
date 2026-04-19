package com.omy;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Main m = new Main();
        //m.caseArrayList();
        //m.caseLinkedList();

        /*"""
        Perform next operations for both: LinkedList and ArrayList:
        add 100 elements into the end of the List
        add 10.000 elements into the end of the List
        add 100.000 elements into the end of the List

        add 100 elements into the middle of the List
        add 10.000 elements into the middle of the List
        add 100.000 elements into the middle of the List

        add 100 elements into the beginning of the List
        add 10.000 elements into the beginning of the List
        add 100.000 elements into the beginning of the List

        remove 100 elements from the end of the List
        remove 10.000 elements from the end of the List
        remove 100.000 elements from the end of the List

        remove 100 elements from the middle of the List
        remove 10.000 elements from the middle of the List
        remove 100.000 elements from the middle of the List

        remove 100 elements from the beginning of the List
        remove 10.000 elements from the beginning of the List
        remove 100.000 elements from the beginning of the List
        """*/

        List<Integer> miListaA = new java.util.LinkedList<>();
        List<Integer> miListaL = new java.util.LinkedList<>();

        long millA = System.nanoTime();
        removeElementsFromEnd(miListaA, 100);
        long deltaA = (System.nanoTime() - millA) / 10000;
        System.out.println("deltaA = " + deltaA);
        long millL = System.nanoTime();
        addElementsToBeginning(miListaL, 100);
        long deltaL = (System.nanoTime() - millA) / 10000;
        System.out.println("deltaL = " + deltaL);
    }

    private void caseArrayList(){
        // 1. Crear el ArrayList con capacidad inicial de 1,000,000
        // Esto optimiza la memoria y el tiempo de ejecución.
        List<Integer> list = new ArrayList<>(1_000_000);

        // 2. Agregar elementos en un bucle
        for (int i = 0; i < 1_000_000; i++) {
            // El autoboxing convierte automáticamente el int 'i' en un objeto Integer
            list.add(i);
        }

        System.out.println("Total de elementos agregados: " + list.size());
    }

    private void caseLinkedList(){
                // 1. Crear el LinkedList
                // Nota: LinkedList no permite definir una capacidad inicial
                List<Integer> list = new LinkedList<>();

                // 2. Agregar elementos en un bucle
                for (int i = 0; i < 1_000_000; i++) {
                    list.add(i);
                }

                System.out.println("Total de elementos en LinkedList: " + list.size());
    }

    public static void addElementsToBeginning(List<Integer> list, int numberOfElementsToAdd){
        for (int i = 0; i < numberOfElementsToAdd; i++) {
            // El índice 0 siempre representa el inicio de la lista
            list.add(0, i);
        }
    }

    public static void addElementsToMiddle(List<Integer> list, int numberOfElementsToAdd) {
        for (int i = 0; i < numberOfElementsToAdd; i++) {
            // Calculamos el medio en cada iteración para que sea exacto
            int middleIndex = list.size() / 2;
            list.add(middleIndex, i);
        }
    }

    public static void addElementsToEnd(List<Integer> list, int numberOfElementsToAdd) {
        for (int i = 0; i < numberOfElementsToAdd; i++) {
            // El método add(E e) añade por defecto al final de la lista
            list.add(i);
        }
    }

    public static void removeElementsFromBeginning(List<Integer> list, int numberOfElementsToRemove) {
        for (int i = 0; i < numberOfElementsToRemove; i++) {
            if (!list.isEmpty()) {
                // Eliminamos siempre el primer elemento (índice 0)
                list.remove(0);
            }
        }
    }

    public static void removeElementsFromMiddle(List<Integer> list, int numberOfElementsToRemove) {
        for (int i = 0; i < numberOfElementsToRemove; i++) {
            if (!list.isEmpty()) {
                // Calculamos el índice central en cada paso
                int middleIndex = list.size() / 2;
                list.remove(middleIndex);
            }
        }
    }

    public static void removeElementsFromEnd(List<Integer> list, int numberOfElementsToRemove) {
        for (int i = 0; i < numberOfElementsToRemove; i++) {
            if (!list.isEmpty()) {
                // El último índice siempre es size() - 1
                list.remove(list.size() - 1);
            }
        }
    }

}
