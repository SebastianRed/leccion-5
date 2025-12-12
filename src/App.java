import model.Libro;

public class App {
    
    public static void main(String[] args) throws Exception {
        Libro libro = new Libro();
        libro = libro.crearLibro();
        System.out.println(libro.toString());
    }

}