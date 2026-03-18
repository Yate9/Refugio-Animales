package edu.LucasMouris.PatitasFelices;

import java.util.ArrayList;

public class Refugio {
    static private int CAPACIDAD_MAXIMA = 5;
    static private ArrayList<Animal> animales;

    public static void admitirAnimal(Animal a){
        if (animales.size()<CAPACIDAD_MAXIMA){
            animales.add(a);
            System.out.printf(a.getNombre()+" Ha sido admitido al refugio con exito\n");
        }else{
            System.out.printf("Capacidad agotada: No se puede admitir a " +a.getNombre()+"\n");
        }
    }

    public static void mostrarAnimales(){
        for (Animal a:animales){
            System.out.println(a.toString());
        }
    }

    public static void hacerConcierto(){
        for (Animal a:animales){
            a.hacerSonido();
        }
    }

    public static ArrayList<Animal> buscarPorEspecie(Animal animalReferencia) {
        if (animalReferencia instanceof Gato) {
            ArrayList<Animal> gatos = new ArrayList<>();
            for (Animal a : animales) {
                if (a instanceof Gato) {
                    gatos.add((Gato) a);
                }
            }
            return gatos;
        } else{
            ArrayList<Animal> perros = new ArrayList<>();
            for (Animal a : animales) {
                if (a instanceof Perro) {
                    perros.add((Perro) a);
                }
            }
            return perros;
        }
    }
    public Refugio(ArrayList<Animal> animales, int capacidadMaxima) {
        this.animales = animales;
        this.CAPACIDAD_MAXIMA = capacidadMaxima;
    }
}
