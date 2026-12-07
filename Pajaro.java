package com.example.Mascotas_jomartinez;

public class Pajaro extends Animal { // HERENCIA Pajaro es un Animal -- reutiliza sus atributos y metodos
    public Pajaro (String nombre, int edad, double peso) {
        super(nombre, edad, peso); // Llamar al constructor padre
    }

    // POLIMORFISMO sobreescribe el metodo abstracto con su propio sonido
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Pio Pio!");
    }

    // SOBRESCRITURA: cambiamos el comportamiento del metodo dormir del padre
    @Override
    public void dormir() {
        System.out.println(getNombre() + " duerme en su nido...zzzzz");
    }

    // METODO EXCLUSIVO de Pajaro (no está en Animal)
    public void volar() {
        System.out.println(getNombre() + " esta volando");
    }
}