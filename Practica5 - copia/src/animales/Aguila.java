/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author velaz
 */
public class Aguila extends Animal implements IVolar{

    public Aguila(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(this.nombre + " hace sonido");
    }

    @Override
    public void volar() {
        System.out.println(this.nombre + " vuela");
    }
    
    public String respirar(){
        return "Aguila respirando";
    }
    
}
