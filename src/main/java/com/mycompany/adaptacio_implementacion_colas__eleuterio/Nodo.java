package com.mycompany.adaptacio_implementacion_colas__eleuterio;

/*
Autor: Eleuterio Hdez Martin
Materia: Estructura de datos
Parcial: 3
Colaborador: Claude

*/
public class Nodo {
    private Cancion dato;
    private Nodo siguiente;
    
    public Nodo(Cancion dat){
        dato = dat;
    }
    
    //setters y getters
    public Cancion getDato(){
        return dato;
    }
    public Nodo getSiguiente(){
        return siguiente;
    }
    public void setDato(Cancion valor){
        dato = valor;
    }
    public void setSiguiente(Nodo valor){
        siguiente = valor;
    }
    
}
