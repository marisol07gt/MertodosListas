/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.metodoslistas;

import java.util.Collection;
import java.util.LinkedList;

/**
 *
 * @author M. Tovar
 */
public class MetodosListas {

    public static void main(String[] args) {
 
        System.out.println(" 1.Metodos Comunes de Collection");

        // Creamos una colección usando LinkedList
        // (LinkedList implementa Collection)
        Collection<String> listaCursos = new LinkedList<>();

        // add(Elemto): Agrega elementos a la colección
        listaCursos.add("Matematicas");
        listaCursos.add("Programacion");
        listaCursos.add("Bases de Datos");

        System.out.println("Coleccion inicial (add): " + listaCursos);

        // size(): sirve para contar cuántos elementos hay dentro de la coleccion
        System.out.println("Tamaño de la coleccion (size): " + listaCursos.size());

        // isEmpty(): indica si la colección esta vacia(true= esta vacia, false = no esta vacia
        System.out.println("Esta vacia? (isEmpty): " + listaCursos.isEmpty());

        // contains(): sirve para verificar si un elemento especifico está dentro de la coleccion.
        System.out.println("Contiene 'Programacion'? (contains): " +
                            listaCursos.contains("Programacion"));

        // iterator(): permite recorrer la coleccion elemento por elemento, es como un dedo señalador que va apuntando a cada elemento dentro de la lista.
        System.out.print("Recorrido con Iterator: ");
        var iterador = listaCursos.iterator();
        while (iterador.hasNext()) { 
            System.out.print(iterador.next() + " | ");
        }
        System.out.println("\n");

        // remove(Object o): elimina el elemento indicado
        listaCursos.remove("Matematicas");
        System.out.println("Despues de eliminar 'Matematicas': " + listaCursos);

        // Agregamos un elemento mas para continuar usando la coleccion
        listaCursos.add("Redes");


        
        
        
        
        System.out.println("\n2. METODOS EXCLUSIVOS DE LinkedList como Pila (LIFO) y Cola (FIFO)");
        // Declaramos directamente un LinkedList para usar sus metodos especiales
        LinkedList<String> listaTareas = new LinkedList<>(); //Crea una lista que permite usar metodos especiales para simular una pila o una cola.

        //pila(lifo)
        System.out.println("\n A) Simulacion de PILA (LIFO)"); //El ultimo en entrar es el primero en salir
        // addFirst(): agrega elementos al INICIO
        listaTareas.addFirst("Tarea A");
        listaTareas.addFirst("Tarea B");
        listaTareas.addFirst("Tarea C"); // osea que esta sera la primera en salir
        System.out.println("Pila despues de addFirst: " + listaTareas);

        // removeFirst(): elimina el PRIMER elemento (parte superior de la pila)
        String tareaSacada = listaTareas.removeFirst(); //Devuelve ese elemento (por eso lo guardamos en tareaSacada)
        System.out.println("Elemento removido (POP): " + tareaSacada); //En una pila (LIFO) representa la operacion POP, o sea:Sacar el elemento que esta arriba de la pila
        System.out.println("Pila despues de removeFirst: " + listaTareas);
        //Se elimina "Tarea C"
        //Se guarda en la variable tareaSacada


        //  FUNCIONAMIENTO COMO COLA (FIFO)
        System.out.println("\n B) Simulacion de COLA (FIFO)");

        // Reiniciamos la lista para hacer una cola
        LinkedList<String> colaPedidos = new LinkedList<>(); //La línea crea una estructura donde los elementos se procesarán en orden de llegada(significa: 
        // el primer elemento que entra será el primero que sale.

        // addLast():agrega elementos al FINAL de la lista.
        // En una cola, el primero en entrar es el primero en salir
        colaPedidos.addLast("Pedido 1");
        colaPedidos.addLast("Pedido 2");
        colaPedidos.addLast("Pedido 3");
        System.out.println("Cola despues de addLast: " + colaPedidos);

        // removeFirst(): elimina el PRIMER elemento (el que lleva mas tiempo esperando) osea que (El primero que entro es el primero que debe salir.
        String pedidoProcesado = colaPedidos.removeFirst(); //osea que quita "Pedido 1", porque fue el primero en entrar.
        System.out.println("Elemento procesado (DEQUEUE): " + pedidoProcesado);//Y "Pedido 1" se guarda en pedidoProcesado: aqui solo pedidio procesando
        System.out.println("Cola despues de removeFirst: " + colaPedidos);  //  y que queda  [Pedido 2, Pedido 3]

        // removeLast(): elimina el último elemento de la LinkedList.
        colaPedidos.removeLast();
        System.out.println("Cola despues de removeLast: " + colaPedidos); //se elimina "Pedido 3", porque está al final.
    }
}
