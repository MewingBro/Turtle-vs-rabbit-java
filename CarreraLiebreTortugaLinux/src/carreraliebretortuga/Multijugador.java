/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package carreraliebretortuga;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author johery
 */
public class Multijugador {
    
    private boolean bandera = true;
    private List<Integer> listaSeleccion = new ArrayList<>();
    private List<Integer> listaResultados = new ArrayList<>();
    private List<Integer> listaGanadores = new ArrayList<>();
    private List<String> listaNombres = new ArrayList<>();

    
    public void IniciarCarrera(int jugadores) throws IOException{
        
        Tortuga tortuga = new Tortuga();
        Liebre liebre = new Liebre();
        
        
        for (int i = 0; i < jugadores; i++) {
            // Pregunta los nombres de jugadores
            listaNombres.add(leerAlfanumerico("Indique el nombre del " + (i + 1) + "º jugador."));
            // Determina si los jugadores seran liebres o tortugas
            listaSeleccion.add((int) (Math.random() * ((2 - 1) + 1)) + 1);
        }
        
        // Pone las posiciones de todos los jugadores en 1
        for (int i : this.listaSeleccion) {
            this.listaResultados.add(1);
        }
       
        do { 
            
            // Espera un segundo
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException ex) {
                Logger.getLogger(Grafico.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            //Limpia la pantalla
            try {
            String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                System.out.print("\033\143");
                new ProcessBuilder("cmd", "/c").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");  
                System.out.flush();  
            }
            } catch (Exception ex) {
                Logger.getLogger(Grafico.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            for (int i = 0; i < this.listaSeleccion.size(); i++) {
                // Se ejecuta este codigo si el jugador es una tortuga
                if (this.listaSeleccion.get(i) == 1) {
                    this.listaResultados.set(i, (this.listaResultados.get(i) + tortuga.CalcularMovimiento()));
                    // Limites para evitar que la tortuga se salga de los limites
                    if (this.listaResultados.get(i) < 1){
                        this.listaResultados.set(i, 1);
                    }
                    if (this.listaResultados.get(i) > 70){
                        this.listaResultados.set(i, 70);
                    }
                    
                    // Imprime la carrera
                    System.out.println(this.listaNombres.get(i) + ":");
                    System.out.print("       ");
                    for (int j = 1; j < 71; j++) {
                        System.out.print("__");
                    }
                    System.out.println("");
                    System.out.print("Inicio[");
                    for (int j = 1; j < 71; j++) {
                        if (this.listaResultados.get(i) == j) {
                        System.out.print("🐢");
                    }  else {
                        System.out.print("  ");
                    }
                    }
                    System.out.println("]Meta");
                    System.out.print("       ");
                    for (int j = 1; j < 71; j++) {
                        System.out.print("▔▔");
                    }
                    System.out.println("");
                    System.out.println("");
                
                // Se ejecuta este codigo si el jugador es una liebre      
                } else {
                    this.listaResultados.set(i, (this.listaResultados.get(i) + liebre.CalcularMovimiento()));
                    // Limites para evitar que la liebre se salga de los limites
                    if (this.listaResultados.get(i) < 1){
                        this.listaResultados.set(i, 1);
                    }
                    if (this.listaResultados.get(i) > 70){
                        this.listaResultados.set(i, 70);
                    }
                    
                    // Imprime la carrera
                    System.out.println(this.listaNombres.get(i) + ":");
                    System.out.print("       ");
                    for (int j = 1; j < 71; j++) {
                        System.out.print("__");
                    }
                    System.out.println("");
                    System.out.print("Inicio[");
                    for (int j = 1; j < 71; j++) {
                        if (this.listaResultados.get(i) == j) {
                        System.out.print("🐇");
                    } else {
                        System.out.print("  ");
                    }
                    }
                    System.out.println("]Meta");
                    System.out.print("       ");
                    for (int j = 1; j < 71; j++) {
                        System.out.print("▔▔");
                    }
                    System.out.println("");
                    System.out.println("");
                }   
                for (int j = 1; j < 80; j++) {
                        System.out.print("--");
                    }   
                    System.out.println("");
                
                // Guarda los ganadores
                if (this.listaResultados.get(i) == 70){
                this.listaGanadores.add(i);
            }
            }
            
        // Determina los ganadores
        if (this.listaGanadores.size() == jugadores) {
            System.out.println("Es un empate entre todos los jugadores!");
            System.out.println("");
            bandera = false;
        } else if (this.listaGanadores.size() > 1) {
            System.out.print("Ha habido un empate entre los siguientes jugadores: ");
            for (int j : this.listaGanadores) {
                System.out.print(listaNombres.get(j) + " ");
            }
            System.out.println("");
            bandera = false;
        } else if (this.listaGanadores.size() == 1) {
            System.out.println("El jugador " + listaNombres.get(this.listaGanadores.get(0)) + " ha ganado.");
            System.out.println("");
            bandera = false;
        }
                     
        } while (bandera);    
        
    }
    
    private static String leerAlfanumerico(String msj) {
        Scanner entrada = new Scanner(System.in);
        System.out.println(msj);
        String ingreso = entrada.nextLine();
        return ingreso;
    }    
}
