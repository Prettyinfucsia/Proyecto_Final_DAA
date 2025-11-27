package fes.aragon.modelo;

import java.io.*;
import java.util.*;

public class EjercicioCuatro {

    static class Punto {
        int x, y;
        Punto(int x, int y) { this.x = x; this.y = y; }
        public String toString() { return x + " " + y; }
    }

    public static List<Punto> leerArchivo() {

        String ruta = "/home/alejandro/Escritorio/Escuela/POO/proyectos/ProyectoFinal/out/production/ProyectoFinal/campo.in";

        List<Punto> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                String[] p = linea.trim().split("\\s+");

                int x = Integer.parseInt(p[0]);
                int y = Integer.parseInt(p[1]);

                if (x == -1 && y == -1) break;

                lista.add(new Punto(x, y));
            }

        } catch (Exception e) {
            System.out.println("❌ Error al leer archivo en: " + ruta);
            System.out.println(e);
        }

        return lista;
    }

    static long cross(Punto a, Punto b, Punto c) {
        return (long)(b.x - a.x)*(c.y - a.y) - (long)(b.y - a.y)*(c.x - a.x);
    }

    public static List<Punto> convexHull(List<Punto> pts) {

        if (pts.size() < 3) {
            System.out.println("❌ No hay suficientes puntos para formar un triángulo.");
            return Collections.emptyList();
        }

        pts.sort(Comparator.<Punto>comparingInt(p -> p.x).thenComparingInt(p -> p.y));

        List<Punto> lower = new ArrayList<>();

        for (Punto p : pts) {
            while (lower.size() >= 2 &&
                    cross(lower.get(lower.size()-2), lower.get(lower.size()-1), p) <= 0)
                lower.remove(lower.size()-1);
            lower.add(p);
        }

        List<Punto> upper = new ArrayList<>();
        Collections.reverse(pts);

        for (Punto p : pts) {
            while (upper.size() >= 2 &&
                    cross(upper.get(upper.size()-2), upper.get(upper.size()-1), p) <= 0)
                upper.remove(upper.size()-1);
            upper.add(p);
        }

        if (!lower.isEmpty()) lower.remove(lower.size() - 1);
        if (!upper.isEmpty()) upper.remove(upper.size() - 1);

        lower.addAll(upper);
        return lower;
    }

    static double area2(Punto a, Punto b, Punto c) {
        return Math.abs(
                a.x * (b.y - c.y) +
                        b.x * (c.y - a.y) +
                        c.x * (a.y - b.y)
        );
    }

    public static List<Punto> mayorTriangulo(List<Punto> hull) {

        if (hull.size() < 3) {
            System.out.println("❌ No hay suficientes puntos para formar un triángulo.");
            return Collections.emptyList();
        }

        int h = hull.size();
        double maxArea = -1;
        Punto A = null, B = null, C = null;

        for (int i = 0; i < h; i++) {
            for (int j = i + 1; j < h; j++) {
                for (int k = j + 1; k < h; k++) {

                    double area = area2(hull.get(i), hull.get(j), hull.get(k));

                    if (area > maxArea) {
                        maxArea = area;
                        A = hull.get(i);
                        B = hull.get(j);
                        C = hull.get(k);
                    }
                }
            }
        }

        return Arrays.asList(A, B, C);
    }

    public static void ejecutar() {

        System.out.println("Leyendo archivo campo.in ...");

        List<Punto> pts = leerArchivo();

        if (pts.isEmpty()) {
            System.out.println("❌ No se pudieron leer puntos. Revisa la ruta del archivo.");
            return;
        }

        System.out.println("Puntos leídos: " + pts.size());

        List<Punto> hull = convexHull(pts);

        if (hull.isEmpty()) {
            System.out.println("❌ No se pudo generar el convex hull.");
            return;
        }

        List<Punto> res = mayorTriangulo(hull);

        if (res.isEmpty()) {
            System.out.println("❌ No se pudo formar un triángulo.");
            return;
        }

        System.out.println("\nTriángulo de mayor área encontrado:");
        res.forEach(System.out::println);
    }
}
