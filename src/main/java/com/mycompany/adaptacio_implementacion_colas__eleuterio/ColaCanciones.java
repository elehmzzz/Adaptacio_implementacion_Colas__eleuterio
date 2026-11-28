package com.mycompany.adaptacio_implementacion_colas__eleuterio;
/*
Autor: Eleuterio Hdez Martin
Materia: Estructura de datos
Parcial: 3
Colaborador: Claude

*/
public class ColaCanciones {
    private Nodo frente;
    private Nodo finaal;
    private int tamanio = 0;
    
    public boolean estaVacia(){
        if(frente==null)
            return true;
        return false;
    }
    
    public int getTamanio(){
        return tamanio;
    }
    
    //metodos de la clase Cola adaptadas al caso de uso: Canciones
    public void enqueue(Cancion valor){
        Nodo nuevo = new Nodo(valor);
        if(estaVacia()){
            frente = nuevo;
        }
        else{
            finaal.setSiguiente(nuevo);
        }
        finaal = nuevo;
        tamanio++;
    }
    
    public Cancion dequeue(){
        if(estaVacia()){
            throw new IllegalStateException("La cola esta vacia");
        }
        
        Cancion valor = frente.getDato();
        frente  = frente.getSiguiente();    // el segundo elemento pasa a ser el nuevo frente
        
        if(estaVacia())
            finaal = null;  //la cola quedó vacia: tambien se limpia
        
        tamanio--;
        return valor;
    }
    
    //el metodo peek devuelve el dato: en este caso una clase Cancion
    public Cancion peek(){
        if(estaVacia()){
            throw new IllegalStateException("La cola está vacia");
        }
        return frente.getDato();
    }
    
    public String mostrarCola(){
        String colaDeCanciones="";
        if(estaVacia())
            return "La cola esta vacía!";
        Nodo aux = frente;
        while(aux != null){
            colaDeCanciones += aux.getDato().toString() + "\n";
            aux = aux.getSiguiente();
        }
        return colaDeCanciones;
    }
    
    
}
