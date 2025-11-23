/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica5;

import animales.*;

/**
 *
 * @author velaz
 */
public class RunPractica5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Delfin d = new Delfin("flipper");
        Aguila a = new Aguila("Real");
        Perro p = new Perro("Chuchin");
        
        String r;
        r = d.respirar();
        System.out.println(r);
        d.despertar();
        d.hacerSonido();
        d.comer();
        d.nadar();
        
        r = a.respirar();
        System.out.println(r);
        a.despertar();
        a.hacerSonido();
        a.comer();
        a.volar();
        
        r = p.respirar();
        System.out.println(r);
        p.despertar();
        p.hacerSonido();
        p.comer();
        p.correr();
        
    }
    
}
