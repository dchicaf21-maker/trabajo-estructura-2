import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }

    @Override
    public String toString() {
        return String.format("%d - %d (Peso: %d)", src, dest, weight);
    }
}

public class KruskalMST {
    // Estructura Union-Find para detectar ciclos
    static class DisjointSet {
        int[] parent;
        public DisjointSet(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        public int find(int i) {
            if (parent[i] == i) return i;
            return parent[i] = find(parent[i]); // Compresión de ruta
        }

        public boolean union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
                return true;
            }
            return false; // Forman ciclo
        }
    }

    public static void ejecutarKruskal(int v, List<Edge> edges) {
        // 1. Ordenar aristas por peso
        Collections.sort(edges);
        
        DisjointSet ds = new DisjointSet(v);
        List<Edge> mst = new ArrayList<>();
        int descartadas = 0;
        int costoTotal = 0;

        System.out.println("--- Ejecución del Algoritmo de Kruskal ---");
        
        for (Edge edge : edges) {
            if (ds.union(edge.src, edge.dest)) {
                mst.add(edge);
                costoTotal += edge.weight;
                System.out.println("Arista seleccionada: " + edge);
            } else {
                descartadas++;
                System.out.println("Arista DESCARTADA (forma ciclo): " + edge);
            }
        }

        System.out.println("\n--- Resumen ---");
        System.out.println("Costo total del MST: " + costoTotal);
        System.out.println("Número de aristas descartadas: " + descartadas);
    }

    public static void main(String[] args) {
        int v = 6;
        List<Edge> allEdges = new ArrayList<>();

        int[][] data = {
            {0, 1, 6}, {0, 2, 1}, {0, 3, 5},
            {1, 2, 2}, {1, 4, 5},
            {2, 3, 2}, {2, 4, 6},
            {3, 5, 4},
            {4, 5, 3}
        };

        for (int[] d : data) {
            allEdges.add(new Edge(d[0], d[1], d[2]));
        }

        ejecutarKruskal(v, allEdges);
    }
}