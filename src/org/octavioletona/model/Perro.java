/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.octavioletona.model;

/**
 *
 * @author informatica
 */
public class Perro extends Animal{
    //atributos de calse: nombre y color
private boolean trucos;
    
    // constructor
    public Perro(String nombre, String color){
        this.nombre = nombre;
        this.color = color;
    }
    public Perro(){}
    //metodos o acciones del objeto
    @Override
    public void  hablar(){
        System.out.println("Guau Guau!");
        
    }
//    public String getNombre(){
//        return this.nombre;
//    }
//    
//    public void setNombre (String nombre){
//        this.nombre = nombre;
//    }
//    public String getColor(){
//        return this.color;
//    }
//    
//    public void setColor (String color){
//        this.color = color;
//    }
}


