package edu.LucasMouris.PatitasFelices;

public class Gato extends Animal{
    private Boolean esCazador;

    @Override
    public  void hacerSonido(){
        System.out.println("Miau Miau");
    }

    public Gato(String chip,String nombre, int edad, Boolean esCazador) {
        super(chip, nombre, edad);
        this.esCazador = esCazador;
    }
}
