import java.util.*;

public class RedComputadoras {
    private Map<Integer, List<Integer>> adyacencia;
    private int numNodos;

    public RedComputadoras(int n) {
        this.numNodos = n;
        this.adyacencia = new HashMap<>();
        for (int i = 0; i < n; i++) {
            adyacencia.put(i, new ArrayList<>());
        }
    }

    
    public void agregarConexion(int origen, int destino) {
        if (origen >= 0 && origen < numNodos && destino >= 0 && destino < numNodos) {
            adyacencia.get(origen).add(destino);
            adyacencia.get(destino).add(origen);
            System.out.println("Conexión establecida: Nodo " + origen + " <-> Nodo " + destino);
        }
    }

    
    public void comunicarNodos(int inicio, int fin) {
        if (inicio == fin) {
            System.out.println("Ya estás en el nodo destino.");
            return;
        }

        Queue<Integer> cola = new LinkedList<>();
        Map<Integer, Integer> padres = new HashMap<>();
        Set<Integer> visitados = new HashSet<>();

        cola.add(inicio);
        visitados.add(inicio);
        padres.put(inicio, -1);

        boolean encontrado = false;
        while (!cola.isEmpty()) {
            int actual = cola.poll();

            if (actual == fin) {
                encontrado = true;
                break;
            }

            for (int vecino : adyacencia.get(actual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    padres.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }

        if (encontrado) {
            System.out.println("Resultado: Los nodos " + inicio + " y " + fin + " PUEDEN comunicarse.");
            reconstruirRuta(inicio, fin, padres);
        } else {
            System.out.println("Resultado: Los nodos " + inicio + " y " + fin + " NO tienen conexión.");
        }
    }

    private void reconstruirRuta(int inicio, int fin, Map<Integer, Integer> padres) {
        List<Integer> ruta = new ArrayList<>();
        Integer paso = fin;
        while (paso != -1) {
            ruta.add(paso);
            paso = padres.get(paso);
        }
        Collections.reverse(ruta);
        
        System.out.print("Ruta óptima (" + (ruta.size() - 1) + " saltos): ");
        for (int i = 0; i < ruta.size(); i++) {
            System.out.print(ruta.get(i) + (i == ruta.size() - 1 ? "" : " -> "));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        RedComputadoras miRed = new RedComputadoras(6);

        
        miRed.agregarConexion(0, 1);
        miRed.agregarConexion(0, 2);
        miRed.agregarConexion(1, 3);
        miRed.agregarConexion(2, 4);
        miRed.agregarConexion(3, 5);
        miRed.agregarConexion(4, 5);

       
        System.out.println("\n--- Consultas de Red ---");
        miRed.comunicarNodos(0, 5); 
        
        System.out.println("\n--- Agregando Bypass (Salto directo) ---");
        miRed.agregarConexion(0, 5);
        miRed.comunicarNodos(0, 5);
    }
}
