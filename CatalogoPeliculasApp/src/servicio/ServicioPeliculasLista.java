/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import dominio.Pelicula;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ecapi
 */
public class ServicioPeliculasLista implements IServicioPeliculas{
    
    private final List<Pelicula> peliculas;

    public ServicioPeliculasLista() {
        this.peliculas = new ArrayList<>();
    }
    

    @Override
    public void listarPeliculas() {
        System.out.println("Listado de peliculas...");
        peliculas.forEach(System.out::println);
        
    }

    @Override
    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
        System.out.println("Se agrego la pelicula: " + pelicula);
    }

    @Override
    public void buscarPelicula(Pelicula pelicula) {
        //Regresa el indice de la pelicula agregada en la lista 
        
        var indice = peliculas.indexOf(pelicula);
            if(indice ==-1){
                System.out.println("No se encontro la pelicula buscada: " + pelicula);
            }else{
            System.out.println("Pelicula encontrada en el indice: " + indice);
            }
        
    }
    
}
