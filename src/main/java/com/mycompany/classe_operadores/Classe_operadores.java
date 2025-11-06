package com.mycompany.classe_operadores;

import javax.swing.JOptionPane;


public class Classe_operadores {

    public static void main(String[] args) {
       int valor1 = 19; 
       int valor2 = 22; 
       String nombre = "lamine yamal";
       String nombre2 = "lionel messi";         
       String usuario = "chopaa";
       String contrasena = "familia12";
       String usuario2 = JOptionPane.showInputDialog("ingrese el usuario");
       String contrasena2 = JOptionPane.showInputDialog("ingrese contrasena");     

       
       
     System.out.println(valor1 < valor2);
     System.out.println(nombre == nombre2);
     System.out.println(valor1 > valor2 && valor1 > valor2);
     
  
     
    if(usuario.equals(usuario2) && contrasena.equals(contrasena2))
    {
        
        JOptionPane.showMessageDialog(null, "bienvenido chopa");
    }
       
    }
    }

