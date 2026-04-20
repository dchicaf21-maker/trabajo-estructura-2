import java.util.*;

public class BFSShortestPath {

    public static void encontrarCaminoMasCorto(int start, int end, int v, List<List<Integer>> adj) {
        boolean[] visited = new boolean[v];
        int[] parent = new int[v];
        Arrays.fill(parent, -1);
        
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        boolean encontrado = false;
        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == end) {
                encontrado = true;
                break;
            }

            for (int neighbor : adj.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = current; // Guardamos el rastro
                    queue.add(neighbor);
                }
            }
        }

        if (encontrado) {
            reconstruirCamino(start, end, parent);
        } else {
            System.out.println("No existe un camino entre " + start + " y " + end);
        }
    }

    private static void reconstruirCamino(int start, int end, int[] parent) {
        List<Integer> path = new ArrayList<>();
        int step = end;
        
        while (step != -1) {
            path.add(step);
            step = parent[step];
        }
        
        Collections.reverse(path);
        
        System.out.print("Camino más corto → ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + (i == path.size() - 1 ? "" : " → "));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int v = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());

        // Definición de aristas (Grafo no ponderado)
        int[][] edges = {
            {0, 1}, {0, 2}, {1, 3}, {2, 3}, {3, 4}, {4, 5}
        };

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]); // Grafo no dirigido
        }

        encontrarCaminoMasCorto(0, 5, v, adj);
    }
}