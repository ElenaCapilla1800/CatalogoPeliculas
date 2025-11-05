/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package presentacion;

import dominio.Pelicula;
import java.util.Scanner;
import servicio.IServicioPeliculas;
import servicio.ServicioPeliculasLista;

/**
 *
 * @author ecapi
 */
public class CatalogoPeliculasApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        var salir = false;
        var consola = new Scanner(System.in);
        
        //Agregamos la implementacion del servicio
        IServicioPeliculas servicioPeliculas = new ServicioPeliculasLista();
        while(!salir){
            try {
                mostrarMenu();
                salir = ejecutarOpciones(consola, servicioPeliculas);
            } catch (Exception e) {
                System.out.println("Ocurrio un error: " + e.getMessage());
            }
            System.out.println();
        }//fin while
    }
        private static void mostrarMenu(){
            System.out.println("""
                               ***Catalogo de peliculas***
                               1. Agregar pelicula
                               2. Listar peliculas
                               3. Buscar pelicula 
                               4. Salir
                               Elige una opcion: 
                               """);
        }
    
        private static boolean ejecutarOpciones(Scanner consola, IServicioPeliculas servicioPeliculas){
            var opcion = Integer.parseInt(consola.nextLine());
            var salir = false;
            switch (opcion) {
                case 1 -> {
                    System.out.println("Introduce el nombre de la pelicula");
                    var nombrePelicula = consola.nextLine();
                    servicioPeliculas.agregarPelicula(new Pelicula(nombrePelicula));
                }
                case 2 -> servicioPeliculas.listarPeliculas();
                case 3 -> {
                    System.out.println("Introduce la pelicula a buscar: ");
                    var buscar = consola.nextLine();
                    servicioPeliculas.buscarPelicula(new Pelicula(buscar));
                }
                case 4 -> {
                    System.out.println("Hasta pronto!");
                    salir = true;
                }
                default -> System.out.println("Opcion no reconocida " + opcion);
            }
            return salir;
            
        
        }
        
    }

    

