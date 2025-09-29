import java.util.*;

public class Ejercicio8 {
    static final int INF = 999999;

    static void rutaMasRapida(int[][] grafo, int src, int dest) {
        int V = grafo.length;
        int[] ancho = new int[V];
        boolean[] vis = new boolean[V];
        int[] parent = new int[V];
        Arrays.fill(ancho, -1);
        Arrays.fill(parent, -1);
        ancho[src] = Integer.MAX_VALUE;

        for (int i = 0; i < V; i++) {
            int u = -1;
            for (int j = 0; j < V; j++) {
                if (!vis[j] && (u == -1 || ancho[j] > ancho[u])) u = j;
            }
            if (ancho[u] == -1) break;
            vis[u] = true;
            for (int v = 0; v < V; v++) {
                if (grafo[u][v] != INF) {
                    int bw = Math.min(ancho[u], grafo[u][v]);
                    if (bw > ancho[v]) {
                        ancho[v] = bw;
                        parent[v] = u;
                    }
                }
            }
        }

        if (ancho[dest] == -1) {
            System.out.println("No hay ruta posible");
            return;
        }

        List<Integer> path = new ArrayList<>();
        for (int v = dest; v != -1; v = parent[v]) path.add(v);
        Collections.reverse(path);

        System.out.print("Ruta más rápida: ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print((char)('A'+path.get(i)));
            if (i < path.size()-1) System.out.print(" → ");
        }
        System.out.println(" (ancho de banda " + ancho[dest] + ")");
    }

    public static void main(String[] args) {
        int INF = 999999;
        int[][] grafo = {
            {0, 5, INF, INF, 3},
            {5, 0, 2, INF, INF},
            {INF, 2, 0, 4, INF},
            {INF, INF, 4, 0, 6},
            {3, INF, INF, 6, 0}
        };
        rutaMasRapida(grafo, 0, 3);
    }
}