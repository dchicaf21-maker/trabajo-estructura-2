import java.util.*;

class Edge {
    int src, dest, weight;

    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return String.format("%d - %d (%d)", src, dest, weight);
    }
}

public class PrimMST {

    public static void calcularPrim(int startNode, int v, List<List<Edge>> adj) {
        boolean[] visited = new boolean[v];
        // PriorityQueue para obtener siempre la arista de menor costo conectada a los nodos visitados
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        List<Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;

        System.out.println("\n--- Ejecución desde el vértice " + startNode + " ---");
        
        visited[startNode] = true;
        // Agregamos todas las aristas que salen del nodo inicial
        pq.addAll(adj.get(startNode));

        while (!pq.isEmpty() && mstEdges.size() < v - 1) {
            Edge edge = pq.poll();

            // Si el destino ya fue visitado, saltamos para evitar ciclos
            if (visited[edge.dest]) continue;

            // Seleccionamos la arista
            visited[edge.dest] = true;
            mstEdges.add(edge);
            totalCost += edge.weight;
            
            System.out.println("Arista seleccionada: " + edge);

            // Agregamos las aristas del nuevo nodo visitado
            for (Edge next : adj.get(edge.dest)) {
                if (!visited[next.dest]) {
                    pq.add(next);
                }
            }
        }

        System.out.println("Costo total del MST: " + totalCost);
    }

    public static void main(String[] args) {
        int v = 6;
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());

        // Definición del grafo (matriz de adyacencia manual)
        int[][] edges = {
            {0, 1, 6}, {0, 2, 1}, {0, 3, 5},
            {1, 2, 2}, {1, 4, 5},
            {2, 3, 2}, {2, 4, 6},
            {3, 5, 4},
            {4, 5, 3}
        };

        for (int[] e : edges) {
            adj.get(e[0]).add(new Edge(e[0], e[1], e[2]));
            adj.get(e[1]).add(new Edge(e[1], e[0], e[2]));
        }

        // Prueba 1: Iniciando desde el vértice 0
        calcularPrim(0, v, adj);

        // Prueba 2: Iniciando desde el vértice 2
        calcularPrim(2, v, adj);
    }
} 
    

