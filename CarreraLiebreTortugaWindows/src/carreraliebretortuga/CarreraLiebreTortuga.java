/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package carreraliebretortuga;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author johery
 */
public class CarreraLiebreTortuga {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        boolean bandera = true;
        int resultado;
        
        // Titulo
        System.out.println("-------------Carrera de Liebre y Tortuga----------------");
        
        // Menu de seleccion
        do {
            System.out.println("Digite el numero de la acción que desea hacer:");
            System.out.println("1- Modo simple.");
            System.out.println("2- Modo tiempo real.");
            System.out.println("3- Modo multijador.");
            System.out.println("4- Salir");
            
            // Se asegura que el numero sea valido 
            resultado = 0;
            try {
                resultado = leerEntero();
                if (resultado < 1 || resultado > 4) {
                System.out.println("!!!!Digite un numero válido por favor.!!!!");
            } else if (resultado == 4) {
                bandera = false;
            }      
            } catch (InputMismatchException e) {
            System.err.println("Debe de ingresar numeros ENTEROS del 1 al 4 en este valor, favor intente de nuevo");
            }
            
            // Ejecuta las distintas clases segun el numero escogido
            switch (resultado) {
                
                // Modo simple (Ejercicio 1 del proyecto) 
                case 1:
                    Simple simple = new Simple();
                {
                    try {
                        limpiarPantalla();
                        simple.IniciarCarrera();
                    } catch (IOException ex) {
                        Logger.getLogger(CarreraLiebreTortuga.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                    break;
                
                // Modo tiempo real (Ejercicio 2 del proyecto)
                case 2:
                    Grafico graf = new Grafico();
                    limpiarPantalla();
                    
                    {
                        try {
                            graf.IniciarCarrera();
                        } catch (IOException ex) {
                            Logger.getLogger(CarreraLiebreTortuga.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }
                    break;
                case 3:
                   
                    limpiarPantalla();
                    limpiarPantalla();
                    Multijugador multijugador = new Multijugador();
                    System.out.println("Cuantos jugadores van a jugar? (Mínimo: 2, Máximo: 6)");
                    
                    
                    {
                        try {
                            int jugadores = 0; 
                            boolean bandera1 = true;
                            do {
                                try {
                                    jugadores = leerEntero(); 
                                    if (jugadores < 2 || jugadores > 6) {
                                        System.out.println("!!!!Digite un numero entero del 2 al 6 por favor.!!!!");
                                    } else {
                                        multijugador.IniciarCarrera(jugadores);
                                        bandera1 = false;
                                    }
                                
                                } catch (InputMismatchException e) {
                                    System.err.println("Debe de ingresar numeros ENTEROS del 2 al 6 en este valor, favor intente de nuevo");
                                }
                            } while (bandera1);
                        } catch (IOException ex) {
                            Logger.getLogger(CarreraLiebreTortuga.class.getName()).log(Level.SEVERE, null, ex);
                        } 
                    }
                    break;
            }                
        } while (bandera);
    }
        
        private static int leerEntero() {
        Scanner entrada = new Scanner(System.in);
        int ingreso = entrada.nextInt();
        return ingreso;
        }
        
        private static void limpiarPantalla() {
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
        }
    
}
