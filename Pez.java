package com.example.Mascotas_jomartinez;

public class Pez extends Animal { // HERENCIA Pez es un Animal -- reutiliza sus atributos y metodos
    private String tipoAgua; // Atributo exclusivo de Pez que indica el tipo de agua en el que vive el pez

    public Pez (String nombre, int edad, double peso, String tipoAgua) {
        super(nombre, edad, peso); // Llamar al constructor padre
        setTipoAgua(tipoAgua); // Ademas de añadir el atributo exclusivo de Pez con setter para evitar errores
    }

    // Getters
    public String getTipoAgua() {
        return this.tipoAgua;
    }
    
    // Setters
    public void setTipoAgua(String tipoAgua) {
        if (tipoAgua.trim() != null && !tipoAgua.trim().isEmpty()) {
            if (tipoAgua == "dulce" || tipoAgua == "salada") {
                this.tipoAgua = tipoAgua;
            }
            else {
                System.out.println("Tipo de agua incorrecto, asignando dulce por defecto");
                this.tipoAgua = "dulce";
            }
        }
    }

    // POLIMORFISMO sobreescribe el metodo abstracto con su propio sonido
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ... (silencio bajo el agua)");
    }

    // SOBRESCRITURA: cambiamos el comportamiento del metodo dormir del padre
    @Override
    public void dormir() {
        System.out.println(getNombre() + " duerme flotando sin cerrar los ojos...zzzzz");
    }

    // METODOS EXCLUSIVOS de Pez (no está en Animal)
    public void nadar() {
        System.out.println(getNombre() + " esta nadando");
    }

    public void soltarBurbujas(int cantidad) {
        System.out.println(getNombre() + " va a soltar " + cantidad + " burbujas");
        for (int i = 0; i <= cantidad; i++) {
            System.out.println(getNombre() + " a soltado una burbuja ");
        }
    }
}