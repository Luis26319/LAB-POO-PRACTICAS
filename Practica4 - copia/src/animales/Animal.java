/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author velaz
 */
public class Animal {
    String nombre;
    
    public Animal(String nombre){
        this.nombre = nombre; 
    }

    public void mostrarNombre(){
        System.out.println("Me llamo:" + this.nombre);
    }
    
    public void hacerSonido(){
        System.out.println("Animal  haciendo un sonido");
    }    
    public String comer(){
        return "Animal  comiendo";
    }
}
