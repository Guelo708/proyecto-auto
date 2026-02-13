package com.actividad;

public class Auto {

   public  String marca;
   public  String modelo;
   public  String color;
   public  int velocidad;

   public void encender (){

    System.out.println(" El auto " + marca + " "+ modelo + " Está encendido");

   }

   public void acelerar(int incremento){
    velocidad += incremento;
    System.out.println("El auto está acelerando a " + velocidad + " km/h. ");
   }

   public void frenar(){
    velocidad = 0;
    System.out.println("El auto se ha detenido.");

   }

   public void  mostrarInformacion (){

    System.out.println("Marca: " + marca);
    System.out.println("Modelo: " + modelo);
    System.out.println("Color: " + color);
    System.out.println("Velocidad actual: " + velocidad + " km/h.");


   }

   

}


