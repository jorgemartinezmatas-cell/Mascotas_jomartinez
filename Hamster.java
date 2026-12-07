package com.example.Mascotas_jomartinez;

public class Hamster extends Animal { // HERENCIA Hamster es un Animal -- reutiliza sus atributos y metodos
    private double pesoAlmacenado; // Atributo exclusivo de Hamster que indica la cantidad de comida almacenada en sus mejillas

    public Hamster (String nombre, int edad, double peso, double pesoAlmacenado) {
        super(nombre, edad, peso); // Llamar al constructor padre
        setPesoAlmacenado(pesoAlmacenado); // Ademas de añadir el atributo exclusivo de Pez con setter para evitar errores
    }

    // Getters
    public double getPesoAlmacenado() {
        return this.pesoAlmacenado;
    }
    
    // Setters
    public void setPesoAlmacenado(double pesoAlmacenado) {
        if (pesoAlmacenado > 0) {
            this.pesoAlmacenado = pesoAlmacenado;
        }
        else {
            System.out.println("Peso incorrecto, asignando 0.0 por defecto");
            this.pesoAlmacenado = 0.0;
        }
    }

    // POLIMORFISMO sobreescribe el metodo abstracto con su propio sonido
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Squeak Squeak!");
    }

    // SOBRESCRITURA: cambiamos el comportamiento del metodo dormir del padre
    @Override
    public void dormir() {
        System.out.println(getNombre() + " duerme de día... ¡pero no para por la noche!");
    }

    // METODOS EXCLUSIVOS de Hamster (no está en Animal)
    public void correrEnRueda() {
        System.out.println(getNombre() + " esta corriendo en su rueda");
    }

    public void almacenarComida(double gramos) {
        if (gramos > 0) {
            setPesoAlmacenado(getPesoAlmacenado() + gramos);
            System.err.println(getNombre() + " ha añadido a sus mejillas " + gramos + " gramos, ahora tiene " + getPesoAlmacenado());
        } else {
            System.out.println("Gramos incorrectos, no se modifica nada por defecto");
        }
    }

    public void vaciarMejillas() {
        setPesoAlmacenado(0.0);
        System.out.println(getNombre() + " se ha comido toda la comida almacenada en sus mejillas");
    }
}