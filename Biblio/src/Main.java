import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro(1, "Principito"));
        biblioteca.agregarLibro(new Libro(2, "Cien años de soledad"));
        biblioteca.agregarLibro(new Libro(3, "Divina Comedia"));

        int opcion;

        do {
            System.out.println("SISTEMA DE LA BIBLIOTECA");
            System.out.println("1. Consultar libros");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    biblioteca.consultarLibros();
                    break;

                case 2:
                    System.out.print("Ingrese ID del libro: ");
                    int idPrestar = sc.nextInt();
                    biblioteca.prestarLibro(idPrestar);
                    break;

                case 3:
                    System.out.print("Ingrese ID del libro: ");
                    int idDevolver = sc.nextInt();
                    biblioteca.devolverLibro(idDevolver);
                    break;

                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}