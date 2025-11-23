/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package animales;

/**
 *
 * @author velaz
 */
public interface IVolar {
    
    void volar();
    
    default int vueloMax(){
        return 14000;
    }
}
