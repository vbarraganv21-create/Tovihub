import java.util.*;

public class Ejercicio6 {
    static final int INF = 999999;

    static void floydWarshall(int[][] grafo) {
        int V = grafo.length;
        int[][] dist = new int[V][V];
        int[][] next = new int[V][V];

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = grafo[i][j];
                if (grafo[i][j] != INF && i != j) next[i][j] = j;
                else next[i][j] = -1;
            }
        }

        for (int k = 0; k < V; k++)
            for (int i = 0; i < V; i++)
                for (int j = 0; j < V; j++)
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i != j) {
                    if (dist[i][j] == INF) {
                        System.out.println((char)('A'+i)+"→"+(char)('A'+j)+" No hay camino");
                    } else {
                        System.out.print("Distancia mínima " + (char)('A'+i) + "→" + (char)('A'+j) + " = " + dist[i][j] + ", Camino: ");
                        imprimirCamino(i, j, next);
                        System.out.println();
                    }
                }
            }
        }
    }

    static void imprimirCamino(int i, int j, int[][] next) {
        if (next[i][j] == -1) return;
        System.out.print((char)('A'+i));
        while (i != j) {
            i = next[i][j];
            System.out.print(" → " + (char)('A'+i));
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
        floydWarshall(grafo);
    }
}
