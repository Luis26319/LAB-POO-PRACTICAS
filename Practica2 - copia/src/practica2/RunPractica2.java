/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica2;

import Transportes.Automovil;
import Transportes.Carro;
/**
 *
 * @author velaz
 */
public class RunPractica2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Automovil auto = new Automovil();
        auto.setMarca("Ford");
        System.out.println("El automovil marca: " + auto.getMarca());
        auto.encenderMotor();
        System.out.println(auto.avanzar());
        System.out.println("----------Carro taurus---------");
         Carro taurus = new Carro(5.0);
         taurus.encenderMotor();
         taurus.displayInfo();
         taurus.avanzaGasolina();
         System.out.println("----------Carro topaz---------");
         Carro topaz = new Carro("Ford" , "2025", 6.0);
         topaz.displayInfo();
         topaz.encenderMotor();
         topaz.avanzaGasolina();
         
         
    }
    
}
