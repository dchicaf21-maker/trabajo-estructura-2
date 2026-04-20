import java.util.*;

class Node implements Comparable<Node> {
    int id;
    int distance;

    public Node(int id, int distance) {
        this.id = id;
        this.distance = distance;
    }

    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.distance, other.distance);
    }
}

class Edge {
    int target;
    int weight;

    public Edge(int target, int weight) {
        this.target = target;
        this.weight = weight;
    }
}

public class DijkstraAlgorithm {

    public static void dijkstra(int startNode, int v, List<List<Edge>> adj) {
        int[] distances = new int[v];
        int[] parents = new int[v];
        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(parents, -1);
        
        PriorityQueue<Node> pq = new PriorityQueue<>();

        distances[startNode] = 0;
        pq.add(new Node(startNode, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.id;

            // Si ya encontramos un camino más corto, ignoramos esta entrada
            if (current.distance > distances[u]) continue;

            for (Edge edge : adj.get(u)) {
                int newDist = distances[u] + edge.weight;
                
                // Relajación de la arista
                if (newDist < distances[edge.target]) {
                    distances[edge.target] = newDist;
                    parents[edge.target] = u;
                    pq.add(new Node(edge.target, newDist));
                }
            }
        }

        imprimirResultados(startNode, distances, parents);
    }

    private static void imprimirResultados(int start, int[] distances, int[] parents) {
        System.out.println("Resultados de Dijkstra desde el vértice " + start + ":");
        System.out.println("Vértice\tDistancia\tCamino");
        
        for (int i = 0; i < distances.length; i++) {
            System.out.print(i + "\t" + (distances[i] == Integer.MAX_VALUE ? "Inf" : distances[i]) + "\t\t");
            imprimirCamino(i, parents);
            System.out.println();
        }
    }

    private static void imprimirCamino(int current, int[] parents) {
        if (current == -1) return;
        imprimirCamino(parents[current], parents);
        System.out.print(current + (parents[current] == -2 ? "" : " "));
    }

    public static void main(String[] args) {
        int v = 5;
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());

        // Grafo dirigido con pesos
        adj.get(0).add(new Edge(1, 10));
        adj.get(0).add(new Edge(4, 3));
        adj.get(1).add(new Edge(2, 2));
        adj.get(1).add(new Edge(4, 4));
        adj.get(2).add(new Edge(3, 9));
        adj.get(3).add(new Edge(2, 7));
        adj.get(4).add(new Edge(1, 1));
        adj.get(4).add(new Edge(2, 8));
        adj.get(4).add(new Edge(3, 2));

        dijkstra(0, v, adj);
    }
}