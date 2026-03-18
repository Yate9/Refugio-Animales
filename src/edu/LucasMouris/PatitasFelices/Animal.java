package edu.LucasMouris.PatitasFelices;

public  class Animal {
    static private String chip;
    private String nombre;
    private int edad;

    public void hacerSonido(){
        System.out.println("El animal emite un sonido genérico");
    }

    public static int calcularEdadHumana(int edadAnimal){
        return edadAnimal*7;
    }

    public Animal(String chip,String nombre, int edad) {
        this.chip = chip;
        this.nombre = nombre;
        this.edad = edad;
    }

    public static String getChip() {
        return chip;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "Chip='" + chip + '\'' +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                '}';
    }
}
