package com.example.Mascotas_jomartinez;
 //hacer hamster (se llena la boca) y pez (nada+)
import java.util.ArrayList;
import java.util.List;

public abstract class Animal {
    // ENCAPSULAMIENTO
    // Atributos privados solo accesibles dentro de la clase
    // El resto del programa debes usar metodos getter y setter
    private String nombre;
    private int edad;
    private double peso;

    public Animal (String nombre, int edad, double peso) { // Uso en todo setter para que valide desde el constructor
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
    }

    // Getters
    public String getNombre() {
        return this.nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public double getPeso() {
        return this.peso;
    }

    // Setters con validación (protegen  el estado del objeto)
    public void setNombre(String nombre) {
        if (nombre.trim() != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }
        else {
            System.out.println("Nombre incorrecto, asignando (Sin nombre) por defecto");
            this.nombre = "(Sin nombre)";
        }
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = 1;
        }
        else {
            System.out.println("Edad incorrecto, asignando 1 por defecto");
            this.peso = 1;
        }
    }

    public void setPeso(double peso) {
        if (peso > 0) {
            this.peso = peso;
        }
        else {
            System.out.println("Peso incorrecto, asignando 1 por defecto");
            this.peso = 1;
        }
    }

    // ABSTRACCION
    // Metodo sin cuerpo ya que cada subclase lo va a tener que implementar
    // No sabemos como suena un animal generico pero se que hace ruido
    public abstract void hacerSonido();

    // Metodo concreto que las subclases va ha heredar sin reescribir
    public void dormir() {
        System.out.println(nombre + " esta durmiendo...zzzzz");
    }

    // Metodo toString para imprimir la info del animal facilmente
    @Override
    public  String toString(){
        return getNombre() + " (Edad: " + getEdad() + " años, Peso: " + getPeso() + " Kg)";
    }

    public static void main(String[] args) {
        // POLIMORFISMO (referencias)
        // Variables de tipo Animal va a apuntar a los objetos Perro/Gato/Pajaro
        List<Animal> animales = new ArrayList<>();

        animales.add(new Perro("Rocky", 3, 12.5));
        animales.add(new Gato("Michi", 2, 4.2));
        animales.add(new Pajaro("Piolin", 1, 0.5));

        System.out.println("---Polimorfismo y Herencia---");
        for (Animal animal : animales) {
            System.out.println("---" + animal.toString() + "---");
            animal.hacerSonido(); // Se decide en ejecucion segun el objeto real 
            animal.dormir(); // Se hereda directamente
            System.out.println();
        }

        // ENCAPSULAMIENTO (setter con validacion)
        System.out.println("---Encapsulamiento---");
        Animal primero = animales.get(0);
        System.out.println("Peso actual de " + primero.getNombre() + " : " + primero.getPeso());
        primero.setPeso(-10); // Intento invalido el setter lo rechaza 
        System.out.println("Peso tras intentar poner -10 : " + primero.getPeso());
        System.out.println("Edad actual de " + primero.getNombre() + " : " + primero.getEdad());
        primero.setEdad(-5); // Intento invalido el setter lo rechaza 
        System.out.println(" Tras setEdad(-5) : " + primero.getEdad()); // sigue siendo 3
        primero.setEdad(4); // valido si cambia
        System.out.println(" Tras setEdad(4) : " + primero.getEdad()); // cambia a 4

        // --------------- Modificacion del metodo main ---------------
        // Añadir los nuevos objetos a la lista
        animales.add(new Pez("Nemo", 1, 0.2, "salada")); // Añadimos un pez
        animales.add(new Hamster("Boli", 1, 0.15, 10.0)); // Añadimos un hamster

        // Comprobar el polimorfismo
        for (Animal animal : animales) {
            if (animal instanceof Pez || animal instanceof Hamster) { // El if lo hago para que solo se muestren los objetos creados
                System.out.println("---" + animal.toString() + "---");
                animal.hacerSonido(); // Se decide en ejecucion segun el objeto real 
                animal.dormir(); // Se hereda directamente
                System.out.println();
            }
        }

        // Probar los métodos exclusivos y las validaciones
        System.out.println("--- MÉTODOS EXCLUSIVOS DE PEZ Y HÁMSTER ---");
        // Pez
        Pez pez = (Pez) animales.get(3);
        pez.nadar();
        pez.soltarBurbujas(5);
        System.out.println("Tipo de agua: " + pez.getTipoAgua());
        pez.setTipoAgua("mar"); // Como el valor no es "dulce" o "salada" se le asignara "dulce" por defecto
        System.out.println("Tipo de agua tras la validación: " + pez.getTipoAgua());
        // Hámster
        Hamster hamster = (Hamster) animales.get(4);
        hamster.correrEnRueda();
        hamster.almacenarComida(15.0);
        System.out.println("Comida almacenada: " + hamster.getPesoAlmacenado() + " g");
        hamster.setPesoAlmacenado(-5); // Como el valor es menor de 0 se le asignara 0.0 por defecto
        System.out.println("Tras setPesoAlmacenado(-5): " + hamster.getPesoAlmacenado() + " g");
        hamster.vaciarMejillas();
    }
}