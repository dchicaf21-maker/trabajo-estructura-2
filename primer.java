import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

public class primer {


    static class DisjointSet {
        int[] parent;
        public DisjointSet(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        public int find(int i) {
            if (parent[i] == i) return i;
            return parent[i] = find(parent[i]);
        }
        public void union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) parent[rootI] = rootJ;
        }
    }

    public static int kruskal(int v, List<Edge> edges) {
        Collections.sort(edges);
        DisjointSet ds = new DisjointSet(v);
        int mstCost = 0;

        for (Edge edge : edges) {
            if (ds.find(edge.src) != ds.find(edge.dest)) {
                ds.union(edge.src, edge.dest);
                mstCost += edge.weight;
            }
        }
        return mstCost;
    }

    public static int prim(int v, List<List<Edge>> adj) {
        boolean[] visited = new boolean[v];
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        int mstCost = 0;

        
        visited[0] = true;
        for (Edge e : adj.get(0)) pq.add(e);

        int edgesCount = 0;
        while (!pq.isEmpty() && edgesCount < v - 1) {
            Edge edge = pq.poll();
            if (visited[edge.dest]) continue;

            visited[edge.dest] = true;
            mstCost += edge.weight;
            edgesCount++;

            for (Edge next : adj.get(edge.dest)) {
                if (!visited[next.dest]) pq.add(next);
            }
        }
        return mstCost;
    }

    public static void main(String[] args) {
        int v = 6;
        List<Edge> allEdges = new ArrayList<>();
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());

        int[][] data = {
            {0, 1, 6}, {0, 2, 1}, {0, 3, 5},
            {1, 2, 2}, {1, 4, 5},
            {2, 3, 2}, {2, 4, 6},
            {3, 5, 4},
            {4, 5, 3}
        };

        for (int[] d : data) {
            allEdges.add(new Edge(d[0], d[1], d[2]));
            adj.get(d[0]).add(new Edge(d[0], d[1], d[2]));
            adj.get(d[1]).add(new Edge(d[1], d[0], d[2]));
        }

        System.out.println("Costo MST (Kruskal): " + kruskal(v, allEdges));
        System.out.println("Costo MST (Prim): " + prim(v, adj));
    }
}