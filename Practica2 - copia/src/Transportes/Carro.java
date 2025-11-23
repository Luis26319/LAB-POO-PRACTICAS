/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Transportes;

/**
 *
 * @author velaz
 */
public class Carro {
    
    String marca;
    String modelo;
    Double gasolina;
    
    public Carro(Double gasolina){
        this.gasolina = gasolina;
    }
    
    
    public Carro(String marca, String modelo, Double gasolina){
        this.marca = marca;
        this.modelo = modelo;
        this.gasolina = gasolina;
    }
    
    
    public void displayInfo(){
        System.out.println("Marca: " + marca +", Modelo: " + modelo);
    }
    public void encenderMotor(){

        System.out.println("Motor automovil encendido");
    }
    
    public void avanzaGasolina(){
        if (gasolina <= 5) {
            System.out.println("No puedes dar vuelta, pero si avanzar derecho unicamente 100 metros");
        }
        if (gasolina > 5){
            System.out.println("Puedes dar vuelta y avanzar mas de 200 metros");
        }
    }
    
    
    
 }
