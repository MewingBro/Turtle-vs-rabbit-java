/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package carreraliebretortuga;

/**
 *
 * @author johery
 */
public class Liebre {
    
   private int movimiento;
   private int avance;
    
   public int CalcularMovimiento(){
       // Calcula la posibilidad de movimiento de la liebre 
       this.movimiento = (int) (Math.random() * ((100 - 1) + 1)) + 1; 
       
       // Determina el avance de la tortuga segun la probabilidad
       if (this.movimiento >= 1 && this.movimiento <= 20) {
                this.avance = 0;
            } else if (this.movimiento > 20 && this.movimiento <= 40) {
                this.avance = 9;
            } else if (this.movimiento > 40 && this.movimiento <= 50){
                this.avance = -12;
            } else if (this.movimiento > 50 && this.movimiento <= 80) {
                this.avance = 1;
            } else {
                this.avance = -2;
            }    
       return this.avance;
    }
}
