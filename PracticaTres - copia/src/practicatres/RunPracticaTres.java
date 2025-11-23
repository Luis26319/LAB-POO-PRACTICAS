/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicatres;

/**
 *
 * @author velaz
 */
public class RunPracticaTres {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    
        CuentaBancaria cuentaBanamex = new CuentaBancaria();
        cuentaBanamex.setNumeroCuenta("98765432");
        cuentaBanamex.setTitular("Luis Moreno");
        cuentaBanamex.setSaldo(5000);
        
        System.out.println("Saldo Inicial "+ cuentaBanamex.getSaldo());
        
        cuentaBanamex.depositar(500);
        System.out.println("Despues del deposito: "+ cuentaBanamex.getSaldo());
        
        cuentaBanamex.retirar(400);
        System.out.println("Despues del retiro: "+ cuentaBanamex.getSaldo());
    
        cuentaBanamex.retirar(6400);
    }
    
}
