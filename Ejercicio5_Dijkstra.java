import java.util.*;

public class Ejercicio5_Dijkstra {

    static final int N   = 10;
    static final int INF = Integer.MAX_VALUE / 2;
    static int[][] adj   = {
        //  0   1   2   3   4   5   6   7   8   9
        {   0,  4,  0,  0,  0, 85,  0,  0,  0,  0 },  // 0
        {   4,  0,  8,  0,  0,  0,  0,  0,  0,  0 },  // 1
        {   0,  8,  0,  7,  0,  0,  0,  2,  0,  0 },  // 2
        {   0,  0,  7,  0,  9,  0,  0,  0,  0, 14 },  // 3
        {   0,  0,  0,  9,  0, 10,  0,  0,  0,  0 },  // 4
        {  85,  0,  0,  0, 10,  0,  2,  0,  0,  0 },  // 5
        {   0,  0,  0,  0,  0,  2,  0,  1,  6,  0 },  // 6
        {   0,  0,  2,  0,  0,  0,  1,  0,  0, 20 },  // 7
        {   0,  0,  0,  0,  0,  0,  6,  0,  0,  3 },  // 8
        {   0,  0,  0, 14,  0,  0,  0, 20,  3,  0 },  // 9
    };

    public static void main(String[] args) {
        int[][] distancias = new int[N][N];
        int[] sumaDist = new int[N];

        System.out.println("=== DIJKSTRA DESDE TODOS LOS VÉRTICES ===\n");

        for (int src = 0; src < N; src++) {
            distancias[src] = dijkstra(src);
            System.out.print("Desde vértice " + src + ":  ");
            for (int d : distancias[src])
                System.out.printf("%5s", d == INF ? "∞" : d);
            System.out.println();
        }

        // Calcular suma total de distancias por vértice
        System.out.println("\n=== SUMA DE DISTANCIAS POR VÉRTICE ===");
        int vertCentral = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                if (distancias[i][j] != INF) sumaDist[i] += distancias[i][j];
            System.out.printf("Vértice %d: suma = %d%n", i, sumaDist[i]);
            if (sumaDist[i] < sumaDist[vertCentral]) vertCentral = i;
        }

        System.out.println("\n=== VÉRTICE MÁS CENTRAL ===");
        System.out.println("El vértice más central es: " + vertCentral +
                " (suma de distancias = " + sumaDist[vertCentral] + ")");
    }

    static int[] dijkstra(int src) {
        int[] dist    = new int[N];
        boolean[] vis = new boolean[N];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int i = 0; i < N; i++) {
            int u = -1;
            for (int j = 0; j < N; j++)
                if (!vis[j] && (u == -1 || dist[j] < dist[u])) u = j;
            if (u == -1 || dist[u] == INF) break;
            vis[u] = true;
            for (int v = 0; v < N; v++)
                if (adj[u][v] != 0 && dist[u] + adj[u][v] < dist[v])
                    dist[v] = dist[u] + adj[u][v];
        }
        return dist;
    }
}
