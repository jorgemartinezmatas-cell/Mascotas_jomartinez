package com.example.Mascotas_jomartinez;

public class Gato extends Animal { // HERENCIA Gato es un Animal -- reutiliza sus atributos y metodos
    public Gato (String nombre, int edad, double peso) {
        super(nombre, edad, peso); // Llamar al constructor padre
    }

    // POLIMORFISMO sobreescribe el metodo abstracto con su propio sonido
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Miau Miau!");
    }
    
    // METODO EXCLUSIVO de Gato (no está en Animal)
    public void ronronear(){
        System.out.println(getNombre() + "hace prrrr de lo más a gusto");
    }
}