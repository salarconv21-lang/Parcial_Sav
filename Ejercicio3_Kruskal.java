import java.util.*;

public class Ejercicio3_Kruskal {

    static final int N = 10;

    public static void main(String[] args) {
        // Grafo con aristas negativas y positivas (lista de aristas)
        List<int[]> aristas = new ArrayList<>(Arrays.asList(
            new int[]{0,1, 10}, new int[]{0,2, -5},  new int[]{1,3, 15},
            new int[]{1,4,  7}, new int[]{2,3, -8},  new int[]{2,5, 12},
            new int[]{3,6, 20}, new int[]{4,5, -3},  new int[]{4,7,  9},
            new int[]{5,6,  6}, new int[]{5,8, -11}, new int[]{6,9, 14},
            new int[]{7,8,  4}, new int[]{8,9, -2},  new int[]{3,7, 18},
            new int[]{1,5, 11}, new int[]{0,4, 16},  new int[]{6,8,  5}
        ));

        // 1. Mostrar aristas ordenadas por peso
        aristas.sort(Comparator.comparingInt(e -> e[2]));
        System.out.println("=== ARISTAS ORDENADAS POR PESO ===");
        System.out.printf("%-12s %-12s %-8s%n", "Vértice U", "Vértice V", "Peso");
        for (int[] e : aristas)
            System.out.printf("    %d          %d          %d%n", e[0], e[1], e[2]);

        // 2. Ejecutar Kruskal contando ciclos descartados
        int[] parent = new int[N];
        int[] rank   = new int[N];
        for (int i = 0; i < N; i++) parent[i] = i;

        List<int[]> mst = new ArrayList<>();
        int ciclosDescartados = 0;
        int costoTotal = 0;

        System.out.println("\n=== PROCESO DE KRUSKAL ===");
        for (int[] e : aristas) {
            int pu = find(parent, e[0]);
            int pv = find(parent, e[1]);
            if (pu != pv) {
                mst.add(e);
                costoTotal += e[2];
                union(parent, rank, pu, pv);
                System.out.printf("  Arista (%d-%d) peso %4d  → AGREGADA%n", e[0], e[1], e[2]);
            } else {
                ciclosDescartados++;
                System.out.printf("  Arista (%d-%d) peso %4d  → CICLO detectado, descartada%n", e[0], e[1], e[2]);
            }
            if (mst.size() == N - 1) break;
        }

        // 3. Resultados finales
        System.out.println("\n=== MST RESULTANTE ===");
        for (int[] e : mst)
            System.out.printf("  (%d) -- (%d)   peso: %d%n", e[0], e[1], e[2]);
        System.out.println("\nCosto total del MST: " + costoTotal);
        System.out.println("Ciclos potenciales detectados y descartados: " + ciclosDescartados);
    }

    static int find(int[] parent, int x) {
        while (parent[x] != x) x = parent[x] = parent[parent[x]];
        return x;
    }

    static void union(int[] parent, int[] rank, int a, int b) {
        if (rank[a] < rank[b]) { int t = a; a = b; b = t; }
        parent[b] = a;
        if (rank[a] == rank[b]) rank[a]++;
    }
}
