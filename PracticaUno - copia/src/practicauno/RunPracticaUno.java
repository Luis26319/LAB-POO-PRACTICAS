/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicauno;

import Calculador.Calculadora;

/**
 *
 * @author velaz
 */
public class RunPracticaUno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        Calculadora casio = new Calculadora();
        
        System.out.println(casio.suma(10, 20));
        System.out.println(casio.resta(20, 10));
        System.out.println(casio.multiplicacion(10, 20));
        System.out.println(casio.division(20, 10));
    }
    
}
