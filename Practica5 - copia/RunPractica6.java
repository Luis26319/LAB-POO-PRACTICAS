/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica6;


import java.util.*;
import transportes.Vehiculo;



/**
 *
 * @author velaz
 */
public class RunPractica6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
  
        // TODO code application logic here
        
        AutoHibrido b = new AutoHibrido("byd","dolphin",30.000);
        System.out.println(b.tipo());
        b.acelerar();
        b.acelerar(0);
        b.cargar(10);
        b.cargarGas(12);
        
        AutoElectrico e = new AutoElectrico("tesla","cybertruck",11.000);
        System.out.println(e.tipo());
        e.acelerar();
        e.acelerar(10);
        e.cargar(10);
        
        AutoCombustion c = new AutoCombustion("honda","brv",42.000);
        System.out.println(c.tipo());
        c.acelerar();
        c.acelerar(21);
        c.cargarGas(11);
        
        Vehiculo g = new AutoHibrido("byd","dolphin",30.000);
        Vehiculo l = new AutoElectrico("tesla","cybertruck",11.000);
        Vehiculo o = new AutoCombustion("honda","brv",42.000);
        
        List<Vehiculo> flota = Arrays.asList(b,g,e,c);
       
        for (Vehiculo v : flota) {
            System.out.println("Vehiculo: " + v.tipo());
            v.acelerar();
        }
    }
}
    

