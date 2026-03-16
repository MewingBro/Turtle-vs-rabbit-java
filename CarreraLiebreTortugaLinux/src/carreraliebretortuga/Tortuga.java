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
public class Tortuga {

    int movimiento;
    int avance;
    
    public int CalcularMovimiento(){
        // Calcula la posibilidad de movimiento de la tortuga
            this.movimiento = (int) (Math.random() * ((100 - 1) + 1)) + 1;
            
            // Determina el avance de la tortuga segun la probabilidad
            if (this.movimiento >= 1 && this.movimiento <= 50) {
                this.avance = 3;
            } else if (this.movimiento > 50 && this.movimiento <= 70) {
                this.avance = -6;
            } else {
                this.avance = 1;
            }
        return this.avance;
    }

}
