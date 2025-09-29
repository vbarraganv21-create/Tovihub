import java.util.*;

public class Ejercicio7 {
    static final int INF = 999999;

    static void warshall(int[][] grafo) {
        int V = grafo.length;
        boolean[][] reach = new boolean[V][V];
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                reach[i][j] = (grafo[i][j] != INF);

        for (int k = 0; k < V; k++)
            for (int i = 0; i < V; i++)
                for (int j = 0; j < V; j++)
                    reach[i][j] = reach[i][j] || (reach[i][k] && reach[k][j]);

        System.out.println("Matriz de alcanzabilidad:");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++)
                System.out.print((reach[i][j] ? 1 : 0) + " ");
            System.out.println();
        }

        boolean[] vis = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                List<Character> comp = new ArrayList<>();
                for (int j = 0; j < V; j++) {
                    if (reach[i][j] && reach[j][i]) {
                        vis[j] = true;
                        comp.add((char)('A'+j));
                    }
                }
                System.out.println("Componente fuertemente conexo: " + comp);
            }
        }
    }

    public static void main(String[] args) {
        int INF = 999999;
        int[][] grafo = {
            {0, 1, INF, INF, INF},
            {INF, 0, 1, INF, INF},
            {INF, INF, 0, 1, INF},
            {INF, INF, INF, 0, 1},
            {1, INF, INF, INF, 0}
        };
        warshall(grafo);
    }
}