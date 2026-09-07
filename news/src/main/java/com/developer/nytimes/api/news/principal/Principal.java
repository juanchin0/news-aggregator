package com.developer.nytimes.api.news.principal;

import com.developer.nytimes.api.news.entity.Articulo;
import com.developer.nytimes.api.news.entity.Autor;
import com.developer.nytimes.api.news.model.guardian.*;
import com.developer.nytimes.api.news.model.nytimes.DatosNoticesNYTimes;
import com.developer.nytimes.api.news.model.nytimes.Documentos;
import com.developer.nytimes.api.news.model.nytimes.NoticesNYTimes;
import com.developer.nytimes.api.news.repository.AutorRepository;
import com.developer.nytimes.api.news.repository.NewsRepository;
import com.developer.nytimes.api.news.service.ConsumoAPI;
import com.developer.nytimes.api.news.service.ConvierteDatos;

import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private final String URL_NYTimes = "https://api.nytimes.com/svc/search/v2/articlesearch.json?q=";
    private final String API_KEY_NYTimes = "";
    private final String URL_TGuardian = "https://content.guardianapis.com/search?q=";
    private final String API_KEY_TGuardian = "";
    ConvierteDatos conversor = new ConvierteDatos();
    List<NoticesNYTimes> noticesNYTimesList = new ArrayList<>();
    List<NoticesTGuardian> noticesTGuardianList = new ArrayList<>();
    private NewsRepository repositorio;
    private AutorRepository autorRepositorio;

    public Principal(NewsRepository newsRepository, AutorRepository autorRepository) {
        this.repositorio = newsRepository;
        this.autorRepositorio = autorRepository;
    }

    public void MuestraElMenu() {
        var opcion = 0;
        while (opcion != 9) {
            System.out.println("""
                   \s
                    1 - Buscar artículos por tema
                    2 - Mostrar todos los artículos encontrados en New York Times\s
                    3 - Mostrar todos los artículos encontrados en The Guardian\s
                    4 - Mostrar los articulos guardados en la BD\s
                    5 - Buscar articulos por titulo
                    9 - Salir
                   \s""");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1 -> buscarArticulos();
                case 2 -> mostrarArticulosBuscadosEnNYTimes();
                case 3 -> mostrarArticulosBuscadosEnTGuardian();
                case 4 -> mostrarArticulosGuardadosEnLaBD();
                case 5 -> buscarArticulosPorTitulo();
                case 9 -> System.out.println("saliendo...");
                default -> System.out.println("Opción no valida");
            }
        }
    }

    private void buscarArticulos() {
        System.out.println("sobre que temas de artículos estas interesado: ");
        var tema = teclado.nextLine();
        //Artículo buscadas API NYTimes
        var jsonNYT = consumoAPI.obtenerDatos(URL_NYTimes + tema.replace(" ", "+") + API_KEY_NYTimes);
        var datosNYT = conversor.obtenerDatos(jsonNYT, DatosNoticesNYTimes.class);
        //Se agrega los articulos encontrados por tema a la lista noticesNYTimesList
        noticesNYTimesList.add(new NoticesNYTimes(datosNYT));
        System.out.println("");//Mostrar los articulos encontrados
        System.out.println("Articulo encontrados en New York Times:");
        datosNYT.respuesta().documentos()
                .forEach(doc -> {
                    Articulo articulo = new Articulo(doc);
                    //Procesamos los autores
                    if (doc.original() != null && doc.original().firma() != null) {
                        List<Autor> autores = Arrays.stream(
                                        doc.original().firma()
                                                .replace("By ", "")
                                                .split(", | and "))
                                .map(nombre -> autorRepositorio.findByNombre(nombre.trim())
                                        .orElseGet(() -> {
                                            Autor nuevo = new Autor();
                                            nuevo.setNombre(nombre.trim());
                                            return autorRepositorio.save(nuevo);
                                        }))
                                .collect(Collectors.toList());
                        articulo.setAutores(autores);
                    }
                    repositorio.save(articulo);
                });
        System.out.println("");
        //Artículo buscado API TGuardian
        var jsonNTGuardian = consumoAPI.obtenerDatos(URL_TGuardian + tema.replace(" ", "-") + API_KEY_TGuardian);
        var datosNTGuardian = conversor.obtenerDatos(jsonNTGuardian, DatosTGuardian.class);
        //Se agrega los articulos encontrados por tema a la lista noticesNTGuardian
        noticesTGuardianList.add(new NoticesTGuardian(datosNTGuardian));
        System.out.println("Articulo encontrados en The Guardian:");
        datosNTGuardian.respuestaTGuardian().resultados()
                .forEach(doc -> {
                    Articulo articulo = new Articulo(doc);//Lo guardamos en un variable artículo para después usarlo
                    if (doc.etiquetas() != null && !doc.etiquetas().isEmpty()){
                        List<Autor> autores = doc.etiquetas().stream()//Se crea una lista con los autores
                                .map(e -> autorRepositorio.findByNombre(e.firma())
                                        .orElseGet(() -> {
                                            Autor nuevo = new Autor();
                                            nuevo.setNombre(e.firma());
                                            return autorRepositorio.save(nuevo);
                                        })).collect(Collectors.toList());
                        articulo.setAutores(autores);
                    }
                    repositorio.save(articulo);
                });

    }
    private void mostrarArticulosBuscadosEnNYTimes() {
        List<Documentos> documentosList = noticesNYTimesList.stream()
                .flatMap(n -> n.getDocumentos().stream())
                .collect(Collectors.toList());

        System.out.println("Articulo encontrados en New York Times ordenados alfabéticamente: ");
        documentosList.stream()
                .sorted((a, b) -> a.titular().principal().compareTo(b.titular().principal()))
                .forEach(doc -> System.out.println(
                        "Titular: " + doc.titular().principal() +
                                " | Descripción: " + doc.descripcion() +
                                " | Firma: " + doc.original().firma() +
                                " | Tipo De Articulo: " + doc.tipoDelDocumento() +
                                " | Web URL: " + doc.webURL() +
                                " | Fecha de public ación: " + doc.fechaPublicacion()));

        System.out.println("");
    }

    private void mostrarArticulosBuscadosEnTGuardian() {
        List<ResultadoTGuardian> respuestaTGuardianList = noticesTGuardianList.stream()
                .flatMap(n -> n.getResultadoTGuardian().stream())
                .collect(Collectors.toList());

        System.out.println("Articulo encontrados en The Guardian ordenados alfabéticamente: ");
        respuestaTGuardianList.stream()
                .sorted((a, b) -> a.titulo().compareTo(b.titulo()))
                .forEach(doc -> System.out.println(
                        "Titular: " + doc.titulo() +
                        " | Descripción: " + doc.campos().descripcion() +
                        " | Firma: " + doc.etiquetas().stream().map(Etiquetas::firma).collect(Collectors.joining(", ")) +
                        " | Tipo De Articulo: " + doc.tipoArticulo() +
                        " | Web URL: " + doc.url() +
                        " | Fecha de publicación: " + doc.fechaPublicacion()));

    }

    private void mostrarArticulosGuardadosEnLaBD(){
        List<Articulo> articulos = repositorio.findAll();
        System.out.println("\nArtículos guardados en base de datos: ");
        articulos.forEach(a -> System.out.println(
                "ID: " + a.getId() +
                        " | Fuente: " + a.getFuente() +
                        " | Titular: " + a.getTitulo() +
                        " | Fecha: " + a.getFechaPublicacion() +
                        " | Autores: "  + a.getAutores().stream()
                        .map(Autor::getNombre)
                        .collect(Collectors.joining(", ")) +
                        " | URL: " + a.getUrl()));
        System.out.println("Total: " + articulos.size() + " artículos");
    }

    public void buscarArticulosPorTitulo(){
        System.out.println("Escribe el nombre del articulo que deseas buscar: ");
        var tema = teclado.nextLine();
        List<Articulo> articulosBuscados = repositorio.findByTituloContainsIgnoreCase(tema);

        if (!articulosBuscados.isEmpty()){
            articulosBuscados.forEach(a -> System.out.println(
                    "Titular: " + a.getTitulo() +
                    " | Fuente: " + a.getFuente() +
                            " | Fecha: " + a.getFechaPublicacion()));
        } else {
            System.out.println("No se encontraron artículos con ese termino");
        }
    }
}
