/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica4;
import animales.*;
/**
 *
 * @author velaz
 */
public class RunPractica4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    
        Animal a = new Animal("Electrico");
        a.mostrarNombre();
        a.hacerSonido();
        System.out.println(a.comer());
        
        Gato g = new Gato("Pinut");
        g.mostrarNombre();
        g.vida();
        g.hacerSonido();
        System.out.println(g.comer());
        
        Pajaro p = new Pajaro("Loco");
        p.mostrarNombre();
        p.hacerSonido();
        System.out.println(p.comer());
        p.volar();
        
        Perro pe = new Perro("Chuchin");
        pe.mostrarNombre();
        pe.hacerSonido();
        System.out.println(pe.comer());
        pe.jugar();
    }   
}
