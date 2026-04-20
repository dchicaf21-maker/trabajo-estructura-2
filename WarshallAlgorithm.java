
public class WarshallAlgorithm {

    public static void ejecutarWarshall(int v, int[][] adj) {
        int[][] alcanzabilidad = new int[v][v];

        // Inicializamos la matriz de alcanzabilidad con la matriz de adyacencia
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                alcanzabilidad[i][j] = adj[i][j];
            }
            // Un nodo siempre se alcanza a sí mismo
            alcanzabilidad[i][i] = 1;
        }

        // Algoritmo de Warshall: Triple bucle O(V^3)
        for (int k = 0; k < v; k++) {
            for (int i = 0; i < v; i++) {
                for (int j = 0; j < v; j++) {
                    // Si i puede llegar a k AND k puede llegar a j, entonces i puede llegar a j
                    if (alcanzabilidad[i][j] == 0) {
                        if (alcanzabilidad[i][k] == 1 && alcanzabilidad[k][j] == 1) {
                            alcanzabilidad[i][j] = 1;
                        }
                    }
                }
            }
        }

        mostrarMatriz(alcanzabilidad, v);
        verificarConexidad(alcanzabilidad, v);
    }

    private static void mostrarMatriz(int[][] matriz, int v) {
        System.out.println("Matriz de alcanzabilidad final:");
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static void verificarConexidad(int[][] matriz, int v) {
        boolean esFuertementeConexo = true;
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                if (matriz[i][j] == 0) {
                    esFuertementeConexo = false;
                    break;
                }
            }
        }

        System.out.println("\n¿El grafo es fuertemente conexo? " + (esFuertementeConexo ? "SÍ" : "NO"));
        if (!esFuertementeConexo) {
            System.out.println("Razón: No todos los nodos pueden alcanzar a todos los demás.");
        }
    }

    public static void main(String[] args) {
        int v = 4;
        int[][] adj = new int[v][v];

        // Definición del grafo: 0→1, 1→2, 2→0, 2→3
        adj[0][1] = 1;
        adj[1][2] = 1;
        adj[2][0] = 1;
        adj[2][3] = 1;

        ejecutarWarshall(v, adj);
    }
}
