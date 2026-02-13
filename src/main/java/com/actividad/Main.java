package com.actividad;

public class Main {
    public static void main(String[] args) {
      Auto auto1 = new Auto();
      Auto auto2 = new Auto();

      auto1.marca = "Toyota";
      auto1.color = "Blanco";
      auto1.modelo = "Corolla";
      auto1.velocidad = 70;

      auto2.marca = "Mazda";
      auto2.modelo = "CX-5";
      auto2.color = "Negro";
      auto2.velocidad = 50;

      auto1.encender();
      auto1.acelerar(20);
      auto1.mostrarInformacion();

      auto2.encender();
      auto2.frenar();
      auto2.mostrarInformacion();
    }
}