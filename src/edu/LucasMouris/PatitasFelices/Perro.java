package edu.LucasMouris.PatitasFelices;

public class Perro extends Animal{
    private String raza;

    public Perro(String chip,String nombre, int edad, String raza) {
        super(chip,nombre, edad);
        this.raza = raza;
    }
    @Override
    public  void  hacerSonido(){
        System.out.println("Guau Guau");



    }
}
