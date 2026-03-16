/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package carreraliebretortuga;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author johery
 */
public class Grafico {
    
    private int movtortuga = 0;
    private int movliebre = 0;
    private int movimiento1;
    private int movimiento2;
    private boolean bandera = true;
    private int avance1;
    private int avance2;
    
    public void IniciarCarrera() throws IOException{
        
        Tortuga tortuga = new Tortuga();
        Liebre liebre = new Liebre();
        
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
            
            // Determina el avance de la tortuga segun la probabilidad
            movtortuga = movtortuga + tortuga.CalcularMovimiento();
            
            // Determina el avance de la liebre segun la probabilidad
            movliebre = movliebre + liebre.CalcularMovimiento();
            
            // Limites para la liebre y tortuga
            if (this.movtortuga < 1){
                this.movtortuga = 1;
            }
            
            if (this.movliebre < 1) {
                this.movliebre = 1;
            }
            
            if (this.movtortuga > 70){
                this.movtortuga = 70;
            }
            
            if (this.movliebre > 70){
                this.movliebre = 70;
            }
            
            //Impresion de la carrera
            
            // Imprime la porción de la tortuga
            System.out.println("Tortuga:");
            System.out.print("       ");
                    for (int j = 1; j < 71; j++) {
                        System.out.print("__");
                    }
            System.out.println("");       
            System.out.print("Inicio[");
            for (int i = 1; i < 71; i++) {
                if (this.movtortuga == i) {
                    System.out.print("🐢");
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
            
            // Imprime la linea divisora 
            for (int j = 1; j < 80; j++) {
                System.out.print("--");
            }   
            System.out.println("");
                    
            
            // Imprime la porción de la liebre        
            System.out.println("");
            System.out.println("Liebre:");
            System.out.print("       ");
                    for (int j = 1; j < 71; j++) {
                        System.out.print("__");
                    }
            System.out.println("");
            System.out.print("Inicio[");
            for (int i = 1; i < 71; i++) {
                if (this.movliebre == i) {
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
            
            if (movtortuga == 70 && movliebre == 70){
                System.out.println("Es un empate!");
                System.out.println("");
                bandera = false;
            } else if (movtortuga == 70){
                System.out.println("La tortuga ha ganado!");
                System.out.println("");
                bandera = false;
            } else if (movliebre == 70) {
                System.out.println("La liebre ha ganado!");
                System.out.println("");
                bandera = false;
            }
            
        } while (bandera);    
        
    }
    
}
