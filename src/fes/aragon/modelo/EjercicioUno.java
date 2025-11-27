package fes.aragon.modelo;
import java.util.ArrayList;
import java.util.List;

public class EjercicioUno {

    static class Cell {
        int r, c;
        Cell(int r, int c) { this.r = r; this.c = c; }

        @Override
        public String toString() {
            return "(" + r + "," + c + ")";
        }
    }

    public static boolean existeCamino(int n, int m) {
        boolean[][] visitado = new boolean[n][m];
        return buscarExistencia(0, 0, n, m, visitado);
    }

    private static boolean buscarExistencia(int r, int c, int n, int m, boolean[][] visitado) {
        if (r < 0 || r >= n || c < 0 || c >= m) return false;
        if (visitado[r][c]) return false;

        if (r == n - 1 && c == m - 1) return true;

        visitado[r][c] = true;

        if (buscarExistencia(r, c + 3, n, m, visitado)) return true;
        if (buscarExistencia(r + 2, c, n, m, visitado)) return true;

        visitado[r][c] = false;
        return false;
    }


    public static List<List<Cell>> todasLasRutas(int n, int m) {
        List<List<Cell>> resultados = new ArrayList<>();
        boolean[][] visitado = new boolean[n][m];
        List<Cell> actual = new ArrayList<>();

        buscarTodas(0, 0, n, m, visitado, actual, resultados);
        return resultados;
    }

    private static void buscarTodas(int r, int c, int n, int m,
                                    boolean[][] visitado,
                                    List<Cell> actual,
                                    List<List<Cell>> resultados) {

        if (r < 0 || r >= n || c < 0 || c >= m) return;
        if (visitado[r][c]) return;

        visitado[r][c] = true;
        actual.add(new Cell(r, c));

        if (r == n - 1 && c == m - 1) {
            resultados.add(new ArrayList<>(actual));
        } else {
            buscarTodas(r, c + 3, n, m, visitado, actual, resultados);
            buscarTodas(r + 2, c, n, m, visitado, actual, resultados);
        }

        actual.remove(actual.size() - 1);
        visitado[r][c] = false;
    }
}
