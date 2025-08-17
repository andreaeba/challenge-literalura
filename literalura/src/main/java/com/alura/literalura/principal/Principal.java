package com.alura.literalura.principal;

import com.alura.literalura.model.Datos;
import com.alura.literalura.model.DatosAutor;
import com.alura.literalura.model.DatosLibros;
import com.alura.literalura.model.Resultados;
import com.alura.literalura.service.ConsumoAPI;
import com.alura.literalura.service.ConvierteDatos;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Component
public class Principal {

    private final Scanner sc = new Scanner(System.in);
    private final ConvierteDatos conversor = new ConvierteDatos();
    private ConsumoAPI consumoApi = new ConsumoAPI();


    public Principal(ConsumoAPI consumoApi) {
        this.consumoApi = consumoApi;
    }

    public void muestraElMenu() {

        var option = 0;

        do {

            System.out.println("***Bienvenido a Literalura");
            System.out.println("Por favor inserte una opción");
            System.out.println("1. Buscar libro por título");
            System.out.println("2. Listar libros registrados");
            System.out.println("3. Listar autores registrados");
            System.out.println("4. Listar autores vivos en un determinado año");
            System.out.println("5. Listar libros por idiomas");
            System.out.println("6. Salir");


            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    System.out.println("Por favor escriba el nombre del título");
                    var tituloIngresado = sc.nextLine();

                    try {

                        var json = consumoApi.obtenerDatos("https://gutendex.com/books/?search=" + tituloIngresado);
                        System.out.println("JSON recibido: " + json);

                        var respuesta = conversor.obtenerDatos(json, Resultados.class);

                        if (respuesta.results().isEmpty()) {
                            System.out.println("No se encontraron libros con ese título.");
                        } else {
                            var libro = respuesta.results().get(0); // el primero de la lista
                            System.out.println("\nLibro encontrado:");
                            System.out.println("Título: " + libro.titulo());
                            System.out.println("Autor(es): " + libro.autores().stream().map(DatosAutor::nombre).toList());
                            System.out.println("Idiomas disponibles: " + libro.idiomas());
                            System.out.println("Número de descargas: " + libro.numeroDeDescargas());
                            System.out.println("\n--------------------------------------\n");
                        }


                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;


                case 2:
                    System.out.println("case 2");
                    break;
                case 3:
                    System.out.println("case 3");
                    break;
                case 4:
                    System.out.println("case 4");
                    break;
                case 5:
                    System.out.println("case 5");
                    break;
                case 6:
                    System.out.println("Hasta luego!!!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Usted ha seleccionado una opción incorrecta, por favor vuelta a elegir");

            }


        } while (option > 0 && option <= 6);


    }
}
