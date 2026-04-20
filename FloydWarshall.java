
import java.util.Arrays;

public class FloydWarshall {
    final static int INF = 99999; // Representa infinito

    public static void ejecutarFloyd(int v, int[][] grafo) {
        int[][] dist = new int[v][v];
        int[][] next = new int[v][v];

        // Inicialización de matrices
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                dist[i][j] = grafo[i][j];
                if (grafo[i][j] != INF && i != j) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        // Algoritmo Triple Bucle (O(V^3))
        for (int k = 0; k < v; k++) {
            for (int i = 0; i < v; i++) {
                for (int j = 0; j < v; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        mostrarMatriz(dist, v);
        mostrarCamino(0, 3, next);
    }

    private static void mostrarMatriz(int[][] dist, int v) {
        System.out.println("Matriz de distancias mínimas (Floyd-Warshall):");
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                if (dist[i][j] == INF) System.out.print("INF\t");
                else System.out.print(dist[i][j] + "\t");
            }
            System.out.println();
        }
    }

    private static void mostrarCamino(int u, int v, int[][] next) {
        System.out.print("\nCamino mínimo de " + u + " → " + v + ": ");
        if (next[u][v] == -1) {
            System.out.println("No existe camino.");
            return;
        }
        System.out.print(u);
        while (u != v) {
            u = next[u][v];
            System.out.print(" → " + u);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int v = 5;
        int[][] grafo = new int[v][v];

        // Inicializar con INF y 0 en la diagonal
        for (int[] row : grafo) Arrays.fill(row, INF);
        for (int i = 0; i < v; i++) grafo[i][i] = 0;

        // Datos del grafo anterior
        grafo[0][1] = 10;
        grafo[0][4] = 3;
        grafo[1][2] = 2;
        grafo[1][4] = 4;
        grafo[2][3] = 9;
        grafo[3][2] = 7;
        grafo[4][1] = 1;
        grafo[4][2] = 8;
        grafo[4][3] = 2;

        ejecutarFloyd(v, grafo);
    }
}
