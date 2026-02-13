# Proyecto Auto

Este proyecto es una práctica básica de Programación Orientada a Objetos (POO) en Java.  
Se trabaja con la clase `Auto` y una clase principal `App`(Main) para probar su funcionamiento.

---
- **Clase**: Es como un plano o molde que describe cómo será un objeto.  
  Ejemplo: La clase `Auto` define que un carro tiene atributos como marca, modelo, color y velocidad.

- **Objeto**: Es una instancia concreta de una clase, es decir, el carro real creado a partir del plano.  
  Ejemplo: `Auto auto1 = new Auto();` crea un objeto llamado `auto1`.

- **Atributo**: Son las características o datos que describen al objeto.  
  Ejemplo: `auto1.marca = "Toyota";` asigna la marca al carro.

- **Método**: Son las acciones que el objeto puede realizar.  
  Ejemplo: `auto1.acelerar();` hace que el carro aumente su velocidad.

  ## Guía de Uso

Para compilar y ejecutar el proyecto con Maven desde la terminal:

1. Compilar el proyecto:mvn clean compile
3. Ejecutar la clase principal: mvn exec:java -Dexec.mainClass="com.actividad.App"

---

## Reflexión

En esta práctica **no se usa `private`** porque la idea es aprender la estructura más básica de las clases y objetos en Java, asignando valores directamente a los atributos. 
Al declarar los atributos como `public`, podemos asignarles valores directamente desde el programa principal sin complicaciones.  

En proyectos reales o más avanzados sí se utiliza `private` para proteger los datos de un objeto y evitar que se cambien de manera incorrecta.  
La idea es que, en el futuro, aprenderemos formas de controlar mejor cómo se accede y modifica la información dentro de una clase.  
Por ahora, lo importante es entender cómo crear objetos y cómo interactuar con ellos de la manera más sencilla posible.


  

