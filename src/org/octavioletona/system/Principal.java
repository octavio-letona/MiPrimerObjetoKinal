/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.octavioletona.system;

import org.octavioletona.model.Perro;
import org.octavioletona.model.Gato;
/**
 *
 * @author informatica
 */
public class Principal {
    public static void main(String[] args) {
//        System.out.println("Hola Mundo, este es mi primer objeto");
        //instancia de la clase Perro new
        Perro tomy = new Perro();
        
        System.out.println("nombre: " +tomy.getNombre()+ ".");
        tomy.setNombre("Tomy");
        System.out.println("Nombre despues del set: " + tomy.getNombre() );
        
        System.out.println("Color: " + tomy.getColor());
       tomy.setColor("Verde");
        System.out.println("Color despues del set: "+ tomy.getColor());
       
        
//        tomy.nombre = "Patricio";
       Gato michi = new Gato();
//        michi.maullar() 
        System.out.println("nombre: " +michi.getNombre()+ ".");
        michi.setNombre("michi");
        System.out.println("Nombre despues del set: " + michi.getNombre() );
        
        System.out.println("Color: " + michi.getColor());
       michi.setColor("Azul");
        System.out.println("Color despues del set: "+ michi.getColor());
//        tomy.ladrar();
//        System.out.println("Esta Vivoooooooo!");}
    

      
    
  
    }
}
  
