/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author velaz
 */
public class Gato extends Animal{
    
    public Gato(String nombre) {
        super(nombre);
    }
    
    @Override
    public void hacerSonido(){
        System.out.println("Gato maullando");
    }    
    @Override
    public String comer(){
        return "Gato comiendo";
    }
    
    public void vida(){
        System.out.println("El gato tiene 7 vidas");
    }  
    
}
