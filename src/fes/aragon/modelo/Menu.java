package fes.aragon.modelo;
import java.util.Scanner;
import java.util.List;

public class Menu {

    public void mostrar() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Ejercicio 1");
            System.out.println("2. Ejercicio 4");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            int opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> ejecutarEjercicio1(sc);
                case 2 -> ejecutarEjercicio4();
                case 3 -> {
                    System.out.println("Programa finalizado.");
                    return;
                }
                default -> System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    private void ejecutarEjercicio1(Scanner sc) {
        System.out.println("\n===== EJERCICIO 1 =====");
        System.out.println("Caso de ejemplo: n = 5, m = 7");
        System.out.println("--------------------------------");
        System.out.print("Introduce n (filas): ");
        int n = sc.nextInt();

        System.out.print("Introduce m (columnas): ");
        int m = sc.nextInt();

        System.out.println("\n¿Existe camino? " + EjercicioUno.existeCamino(n, m));

        System.out.println("\nBuscando todas las rutas...");
        List<List<EjercicioUno.Cell>> rutas = EjercicioUno.todasLasRutas(n, m);

        System.out.println("Rutas encontradas: " + rutas.size());
        for (int i = 0; i < rutas.size(); i++) {
            System.out.println("Ruta " + (i + 1) + ": " + rutas.get(i));
        }
    }

    private void ejecutarEjercicio4() {
        System.out.println("\n===== EJERCICIO 4 =====");
        System.out.println("Buscando triángulo de mayor área con archivo campo.in...");
        EjercicioCuatro.ejecutar();
    }
}
