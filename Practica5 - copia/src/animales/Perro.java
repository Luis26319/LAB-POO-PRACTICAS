/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author velaz
 */
public class Perro extends Animal implements ICorrer{
   
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(this.nombre + " hace sonido");
    }

    @Override
    public void correr() {
        System.out.println(this.nombre + " vuela");
    }
    
    public String respirar(){
        return "Perro respirando";
    }
    
}
