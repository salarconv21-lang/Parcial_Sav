import java.util.*;

public class Ejercicio4_CaminoMenorQueX {

    static final int N  = 8;
    static final int INF = Integer.MAX_VALUE / 2;
    // Grafo dirigido representado como lista de adyacencia: {destino, peso}
    static int[][] grafo = {
        // 0        1        2        3        4        5        6        7
        {  0,       5,       0,       0,       0,       0,       0,       0 },  // 0
        {  0,       0,       3,       0,       0,       7,       0,       0 },  // 1
        {  0,       0,       0,       6,       0,       0,       0,       0 },  // 2
        {  0,       0,       0,       0,       2,       0,       0,       0 },  // 3
        {  0,       0,       0,       0,       0,       0,       4,       0 },  // 4
        {  0,       0,       0,       0,       1,       0,       8,       0 },  // 5
        {  0,       0,       0,       0,       0,       0,       0,       9 },  // 6
        {  0,       0,       0,       0,       0,       0,       0,       0 },  // 7
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el vértice origen (0-" + (N-1) + "): ");
        int origen = sc.nextInt();
        System.out.print("Ingresa el vértice destino (0-" + (N-1) + "): ");
        int destino = sc.nextInt();
        System.out.print("Ingresa el valor de X (costo límite): ");
        int X = sc.nextInt();

        // Ejecutar Dijkstra desde el origen
        int[] dist  = new int[N];
        int[] prev  = new int[N];
        boolean[] vis = new boolean[N];
        Arrays.fill(dist, INF);
        Arrays.fill(prev, -1);
        dist[origen] = 0;

        for (int i = 0; i < N; i++) {
            int u = -1;
            for (int j = 0; j < N; j++)
                if (!vis[j] && (u == -1 || dist[j] < dist[u])) u = j;
            if (u == -1 || dist[u] == INF) break;
            vis[u] = true;
            for (int v = 0; v < N; v++) {
                if (grafo[u][v] != 0 && dist[u] + grafo[u][v] < dist[v]) {
                    dist[v] = dist[u] + grafo[u][v];
                    prev[v] = u;
                }
            }
        }

        System.out.println("\n--- Resultado ---");
        if (dist[destino] == INF) {
            System.out.println("No existe ningún camino entre " + origen + " y " + destino + ".");
        } else if (dist[destino] < X) {
            System.out.println("✔ Existe un camino con costo " + dist[destino] + " < " + X);
            System.out.print("  Ruta: ");
            imprimirRuta(prev, destino);
            System.out.println();
        } else {
            System.out.println("No existe un camino con costo menor que " + X +
                    " (el mínimo encontrado es " + dist[destino] + ").");
        }
    }

    static void imprimirRuta(int[] prev, int v) {
        if (prev[v] == -1) { System.out.print(v); return; }
        imprimirRuta(prev, prev[v]);
        System.out.print(" -> " + v);
    }
}
