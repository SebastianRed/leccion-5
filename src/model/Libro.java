package model;

import java.util.Scanner;

public class Libro {

    private String isbn;
    private String titulo;
    private String autor;
    private int numeroPaginas;

    public Libro() {
    }

    public Libro(String isbn, String titulo, String autor, int numeroPaginas) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public Libro crearLibro() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el ISBN: ");
        isbn = sc.nextLine();
        System.out.print("Ingrese el título: ");
        titulo = sc.nextLine();
        System.out.print("Ingrese el autor: ");
        autor = sc.nextLine();
        System.out.print("Ingrese el número de páginas: ");
        numeroPaginas = sc.nextInt();
        Libro libro = new Libro(isbn, titulo, autor, numeroPaginas);
        return libro;
    }

    @Override
    public String toString() {
        return "\nLibro '" + titulo + "'\nISBN: " + isbn + "\nAutor: " + autor + "\nNúmero de páginas: " + numeroPaginas;
    }
    
}