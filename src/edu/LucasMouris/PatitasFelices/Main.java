package edu.LucasMouris.PatitasFelices;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Refugio refugio = new Refugio(new ArrayList<>(), 5);
        Perro perro1 = new Perro("1","Perro1", 10, "Pitbull");
        Perro perro2 = new Perro("2","Perro2", 2, "Pastor Aleman");
        Perro perro3 = new Perro("3","Perro3", 13, "Yorkshire Terrier");
        Gato gato1 = new Gato("4","Gato1", 7, true);
        Gato gato2 = new Gato("5","Gato2", 2, false);
        Gato gato3 = new Gato("6","Gato3", 4, true);
        Refugio.admitirAnimal(perro1);
        Refugio.admitirAnimal(perro2);
        Refugio.admitirAnimal(perro3);
        Refugio.admitirAnimal(gato1);
        Refugio.admitirAnimal(gato2);
        Refugio.admitirAnimal(gato3);
        //Refugio.mostrarAnimales();

        Refugio.hacerConcierto();

        System.out.println(Refugio.buscarPorEspecie(perro1));
        System.out.println(Refugio.buscarPorEspecie(gato1));

        System.out.println(Animal.calcularEdadHumana(perro1.getEdad()));
    }
}
