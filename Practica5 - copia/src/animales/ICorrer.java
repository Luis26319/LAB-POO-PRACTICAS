/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package animales;

/**
 *
 * @author velaz
 */
public interface ICorrer {
    
       void correr();
    
    default int velocidadMax(){
        return 72;
    }
}
