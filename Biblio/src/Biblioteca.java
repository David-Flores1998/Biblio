import java.time.LocalDate;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void consultarLibros() {
        for (Libro l : libros) {
            l.mostrarInfo();
        }
    }

    public Libro consultarLibro(int id) {
        for (Libro l : libros) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }

    public void prestarLibro(int id) {
        Libro l = consultarLibro(id);

        if (l != null && l.verDisponibilidad()) {
            l.setDisponibilidad(false);

            int diasPrestamo = 30;
            LocalDate fechaLimite = LocalDate.now().plusDays(diasPrestamo);
            l.setFechaDevolucion(fechaLimite);

            System.out.println("Libro prestado.");
            System.out.println("Debe devolverse en " + diasPrestamo + " días.");
            System.out.println("Fecha límite: " + fechaLimite);
        } else {
            System.out.println("Libro no disponible.");
        }
    }

    // 🔹 DEVOLVER LIBRO
    public void devolverLibro(int id) {
        Libro l = consultarLibro(id);

        if (l != null) {
            l.setDisponibilidad(true);

            LocalDate hoy = LocalDate.now();
            LocalDate fechaLimite = l.getFechaDevolucion();

            if (fechaLimite != null && fechaLimite.isBefore(hoy)) {
                System.out.println("Devolución con retraso. Se aplica multa.");
            } else {
                System.out.println("Devolución a tiempo.");
            }

            l.setFechaDevolucion(null);
        } else {
            System.out.println("Libro no encontrado.");
        }
    }
}