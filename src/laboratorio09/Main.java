package laboratorio09;

public class Main {

    public static void main(String[] args) {

        try {

            EstudiantePreGrado pre =
                    new EstudiantePreGrado(
                            "Sanchez",
                            "Jose",
                            "2025-I",
                            "A",
                            15,
                            "Particular");

            System.out.println("===== ESTUDIANTE PREGRADO =====");
            System.out.println(pre.mostrar(true));

            System.out.println();

            EstudiantePostGrado post =
                    new EstudiantePostGrado(
                            "Perez",
                            "Carlos",
                            "2025-I",
                            "Bachiller");

            System.out.println("===== ESTUDIANTE POSTGRADO =====");
            System.out.println(post.mostrar(true));

        } catch (NumberFormatException e) {

            System.out.println("Error: dato numérico inválido.");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}