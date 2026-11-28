package com.mycompany.adaptacio_implementacion_colas__eleuterio;

import java.util.Scanner;
/*
Autor: Eleuterio Hdez Martin
Materia: Estructura de datos
Parcial: 3
Colaborador: Claude

*/
public class Adaptacio_implementacion_Colas__eleuterio {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ColaCanciones cola = new ColaCanciones();
        
        int opc = 0;

        do{
            System.out.println("\n===== COLA MUSICAL =====");
            System.out.println("1. Agregar cancion");
            System.out.println("2. Eliminar cancion");
            System.out.println("3. Mostrar cancion al frente");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");            
            opc = Integer.parseInt(sc.nextLine().trim());
            
            switch(opc){
                case 1:
                    //agregamos una cancion usando el metodo de enqueue, metiendo el objeto cancion
                    //lo ingresa al final de la cola
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Artista: ");
                    String artista = sc.nextLine();
                    Cancion rola = new Cancion(titulo, artista);
                    cola.enqueue(rola);
                    System.out.println("Cancion agregada.");
                    System.out.println(cola.mostrarCola());
                    break;
                case 2:
                    //eliminamos la cancion que esta primero oh al frente usando dequeue()
                    //y se muestra la cola actualizada
                    try {
                        Cancion eliminada = cola.dequeue();
                        System.out.println("Cancion eliminada: " + eliminada);
                        System.out.println(cola.mostrarCola());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    //se usa peek para devolver la cancion que esta en frente.
                    //y se muestra el objeto cancion con su titulo y artista
                    try {
                        System.out.println("Cancion al frente: " + cola.peek());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    //en el caso que se quiera salir
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                System.out.println("Opcion no valida.");
            }
            System.out.print("--------------------------------------------------");

            
        }while(opc != 4);
        System.out.print("Saliste del programa...");
        System.out.print("-------COLA DE LA CANCIONES----");
        

        
    }
}
