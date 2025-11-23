/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica10;

import java.io.*;


/**
 *
 * @author velaz
 */
public class RunPractica10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        

        File carpeta = new File("carpeta");
        if (!carpeta.exists()) {
            carpeta.mkdir();
            System.out.println("Carpeta creada");
        } else {
            System.out.println(" Carpeta ya existe");
        }

        File archivo = new File(carpeta, "sucursal1.txt");
        try {
            if (archivo.createNewFile()) {
                System.out.println(" Archivo creado");
            } else {
                System.out.println(" Archivo ya existe");
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
        
        File arch = new File(carpeta, "sucursal2.txt");
        try {
            if (arch.createNewFile()) {
                System.out.println(" Archivo creado");
            } else {
                System.out.println(" Archivo ya existe");
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
        
        File archi = new File(carpeta, "sucursal3.txt");
        try {
            if (archi.createNewFile()) {
                System.out.println(" Archivo creado");
            } else {
                System.out.println(" Archivo ya existe");
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
        escribirArchivo(archivo, new String[]{"Ana", "Luis", "Sofía"});
        LectorArchivo hilo1 = new LectorArchivo(archivo);
        hilo1.setName("Hilo-1");
        
        escribirArchivo(arch, new String[]{"Carlos", "Marta", "Pedro"});
        LectorArchivo hilo2 = new LectorArchivo(arch);
        hilo2.setName("Hilo-2");
        
        escribirArchivo(archi, new String[]{"Laura", "Jorge", "Diego"});
        LectorArchivo hilo3 = new LectorArchivo(archi);
        hilo3.setName("Hilo-3");

       
        hilo1.start();
        hilo2.start();
        hilo3.start();
    }

    private static void escribirArchivo(File archivo, String[] datos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (String nombre : datos) {
                bw.write(nombre);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error escribiendo en " + archivo.getName());
        }
    }
}
