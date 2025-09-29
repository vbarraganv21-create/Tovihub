import java.util.*;

public class Ejercicio5 {
    static final int INF = 999999;

    static void dijkstra(int[][] grafo, int src) {
        int V = grafo.length;
        int[] dist = new int[V];
        int[] parent = new int[V];
        boolean[] vis = new boolean[V];
        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        for (int i = 0; i < V; i++) {
            int u = -1;
            for (int j = 0; j < V; j++)
                if (!vis[j] && (u == -1 || dist[j] < dist[u])) u = j;
            if (dist[u] == INF) break;
            vis[u] = true;
            for (int v = 0; v < V; v++) {
                if (grafo[u][v] != INF && dist[u] + grafo[u][v] < dist[v]) {
                    dist[v] = dist[u] + grafo[u][v];
                    parent[v] = u;
                }
            }
        }

        for (int i = 0; i < V; i++) {
            if (i != src) {
                if (dist[i] == INF) {
                    System.out.println("No hay camino a " + (char)('A'+i));
                } else {
                    List<Integer> path = new ArrayList<>();
                    for (int v = i; v != -1; v = parent[v]) path.add(v);
                    Collections.reverse(path);
                    System.out.print("Camino a " + (char)('A'+i) + ": ");
                    for (int j = 0; j < path.size(); j++) {
                        System.out.print((char)('A'+path.get(j)));
                        if (j < path.size()-1) System.out.print(" → ");
                    }
                    System.out.println(" (costo " + dist[i] + ")");
                }
            }
        }
    }

    public static void main(String[] args) {
        int INF = 999999;
        int[][] grafo = {
            {0, 2, 4, INF, INF},
            {2, 0, 1, 7, INF},
            {4, 1, 0, INF, 3},
            {INF, 7, INF, 0, 2},
            {INF, INF, 3, 2, 0}
        };
        dijkstra(grafo, 0);
    }
}