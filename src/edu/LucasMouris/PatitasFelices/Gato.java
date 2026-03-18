package edu.LucasMouris.PatitasFelices;

public class Gato extends Animal{
    private Boolean esCazador;

    @Override
    public  void hacerSonido(){
        System.out.println("Miau Miau");
    }

    public Gato(String nombre, int edad, Boolean esCazador) {
        super(nombre, edad);
        this.esCazador = esCazador;
    }
}
