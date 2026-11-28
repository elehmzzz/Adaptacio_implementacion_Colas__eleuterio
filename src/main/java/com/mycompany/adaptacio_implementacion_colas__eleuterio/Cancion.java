package com.mycompany.adaptacio_implementacion_colas__eleuterio;

/*
Autor: Eleuterio Hdez Martin
Materia: Estructura de datos
Parcial: 3
Colaborador: Claude

*/
public class Cancion {
    private String tituloCancion;
    private String artista;
    
    //constructor
    public Cancion(String titulo, String artist){
        tituloCancion = titulo;
        artista = artist;
    }
    
    //setter y getters
    public String getTituloCancion(){
        return tituloCancion;
    }
    public void setTituloCancion(String titulo){
        tituloCancion = titulo;
    }
    public String getArtista(){
        return artista;
    }
    public void setArtista(String art){
        artista = art;
    }
    
    @Override
    public String toString(){
        return tituloCancion + " - " + artista;
    }
    
}
