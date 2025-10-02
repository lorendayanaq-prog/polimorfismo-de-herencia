/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poli;
import java.util.Scanner;
/**
 *
 * @author ALUMNO#
 */

class Animal {
    Scanner sc = new Scanner (System.in);
    
    private String nombre;
    
    public void setNombre (){
        System.out.println("ingrese el nombre: ");
        nombre = sc.nextLine();
    }
    
    public String getNombre(){
        return(nombre);
    }
    
    public void sonido(){
        System.out.println("Animal hace sonido");
    }
}

class perro extends Animal {
    public void sonido(){
        System.out.println("guau guau guau");
    }
}

class gato extends Animal {
    public void sonido(){
        System.out.println("miau miau miau");
    }
}


public class Poli {

    public static void main(String[] args) {
       Animal lulu = new Animal();
       lulu.sonido();
       
       
      lulu = new perro();
      lulu.sonido();
      
        lulu = new gato();
      lulu.sonido();
    }
}
