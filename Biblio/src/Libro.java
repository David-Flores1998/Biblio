import java.time.LocalDate;

public class Libro {
    private int id;
    private String titulo;
    private boolean disponible;

    public Libro(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.disponible = true;
    }

    public int getId() {
        return id;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + id +
                " | Título: " + titulo +
                " | Disponible: " + disponible);
    }

    public void setDisponibilidad(boolean estado) {
        this.disponible = estado;
    }

    public boolean verDisponibilidad() {
        return disponible;
    }

    public LocalDate getFechaDevolucion() {
        return null;
    }

    public void setFechaDevolucion(Object o) {
    }
}