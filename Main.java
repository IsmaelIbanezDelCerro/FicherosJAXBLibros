package org.example;


import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    public static Libreria libreriaGetafe;

    public static void main(String[] args) {
        try {
            JAXBContext contexto = JAXBContext.newInstance(Libreria.class);
            Unmarshaller unmarshaller = contexto.createUnmarshaller();
            libreriaGetafe = (Libreria) unmarshaller.unmarshal(new File("libreria.xml"));
        } catch (JAXBException e) {
            System.err.println(e.getMessage());
        }

        Libreria lib = new Libreria("Las Hojas", "Getafe");
        lib.getLibros().add(new Libro("Miguel de Cervantes", "El Quijote", "Cátedra", "1234", 9.99, 1333));
        lib.getLibros().add(new Libro("Fernando de Rojas", "La Celestina", "Anaya", "4567", 3.5, 987));
        lib.getLibros().add(new Libro("Ismael Ibáñez", "El Capitán Calzoncillos", "Santillana", "0941", 79.99, 2015));

//        //Marshalling --> objetos java a xml
//        Marshaller = contexto.createMarshaller();
//        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
//        System.out.println("Generando XML...");
//        marshaller.marshal(lib, new File("libreria.xml"));
//        marshaller.marshal(lib, System.out);

        //Unmarshalling xml a objetos java
        System.out.println("1. Mostrar títulos");
        System.out.println("2. Mostrar libros de un autor");
        int opcion;
        do {
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1 -> leerTitulos();
                case 2 -> librosDeAutor();
                case 0 -> System.out.println("Saliendo del menú...");
                default -> {
                    System.out.println("Opción no váilda, intenta otra vez.");
                    opcion = sc.nextInt();
                }
            }
        }while (opcion != 0);
    }
    public static void leerTitulos() {
        System.out.println("Leemos el XML..");
        for (int i = 0; i < libreriaGetafe.getLibros().size(); i++) {
            System.out.println(libreriaGetafe.getLibros().get(i).getTitulo());
        }
    }

    public static void librosDeAutor(){
        System.out.print("Escribe el autor: ");
        String autor = sc.nextLine();
        for (int i = 0; i < libreriaGetafe.getLibros().size(); i++) {
            if(Objects.equals(libreriaGetafe.getLibros().get(i).getAutor(), autor)) {
                System.out.println(libreriaGetafe.getLibros().get(i));
            }
        }

    }
}
