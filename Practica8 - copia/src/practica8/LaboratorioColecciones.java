/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica8;

import java.util.*;

/**
 *
 * @author velaz
 */
public class LaboratorioColecciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ArrayList<Producto> listaExhibicion = new ArrayList<>();
        
        listaExhibicion.add(new Producto(1,"Tachones","Oferta"));
        listaExhibicion.add(new Producto(2,"Jersey Tigres","Deporte"));
        listaExhibicion.add(new Producto(3,"Mochila","Utiles Escolares"));
        listaExhibicion.add(new Producto(4,"Iphone 17","Tecnologia"));
        
        for(Producto p : listaExhibicion){
            System.out.println(p);
        }
        
        LinkedList<Producto> colaReabastecer = new LinkedList<>();
        
        colaReabastecer.addFirst(new Producto(5,"Air Pods","Tecnologia"));
        colaReabastecer.addLast(new Producto(6,"Jersey Monterrey","Deporte"));

        for(Producto p : colaReabastecer){
            System.out.println(p);
        }
        
        HashSet<String> categorias = new HashSet<>();
        
        for(Producto p : listaExhibicion){
            categorias.add(p.getCategoria());
        }
        
        categorias.add("Tecnologia");
        categorias.add("Deporte");
        
        System.out.println("Categorias");
        for (String c : categorias) 
        {
            System.out.println(c);
        }

        HashMap<Integer,Producto> mapaPorld = new HashMap<>();
        
        for (Producto p : listaExhibicion) 
        {
            mapaPorld.put(p.getId(), p);
        }
        
        for (Producto p : colaReabastecer)
        {
            mapaPorld.put(p.getId(), p);
        }
        
        int idBuscar = 2;
        System.out.println("Producto con id " + idBuscar + ": " + mapaPorld.get(idBuscar));

        
        System.out.println("Recorriendo el mapa (clave -> valor):");
        for (Map.Entry<Integer, Producto> entry : mapaPorld.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        Iterator<Producto> it = listaExhibicion.iterator();

        while (it.hasNext()) {
            Producto p = it.next();
            if (p.getCategoria().equals("Oferta")) {
                it.remove(); 
            }
        }

       for (Producto p : listaExhibicion) {
            System.out.println(p);
        }
       
       for(Producto p: colaReabastecer)
       {
           System.out.println(p);
       }
    }
}
    
