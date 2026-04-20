import java.util.*;

public class Ejercicio2 {

    static final int N = 10;
    static int[][] adj = new int[N][N];

    public static void main(String[] args) {
        generarGrafo();
        mostrarMatriz();
        primDetallado();
    }

    static void generarGrafo() {
        Random rnd = new Random(7);
        List<Integer> visitados = new ArrayList<>(List.of(0));
        List<Integer> restantes = new ArrayList<>();
        for (int i = 1; i < N; i++) restantes.add(i);
        while (!restantes.isEmpty()) {
            int u = visitados.get(rnd.nextInt(visitados.size()));
            int v = restantes.remove(rnd.nextInt(restantes.size()));
            int w = rnd.nextInt(100) + 1;
            adj[u][v] = w; adj[v][u] = w;
            visitados.add(v);
        }
        for (int i = 0; i < 12; i++) {
            int u = rnd.nextInt(N), v = rnd.nextInt(N);
            if (u != v && adj[u][v] == 0) {
                int w = rnd.nextInt(100) + 1;
                adj[u][v] = w; adj[v][u] = w;
            }
        }
    }

    static void mostrarMatriz() {
        System.out.println("=== MATRIZ DE ADYACENCIA ===");
        System.out.print("   ");
        for (int i = 0; i < N; i++) System.out.printf("%4d", i);
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.printf("%2d:", i);
            for (int j = 0; j < N; j++) System.out.printf("%4d", adj[i][j]);
            System.out.println();
        }
    }

    static void primDetallado() {
        boolean[] enMST = new boolean[N];
        int[] clave  = new int[N];
        int[] padre  = new int[N];
        Arrays.fill(clave, Integer.MAX_VALUE);
        Arrays.fill(padre, -1);
        clave[0] = 0;

        List<Integer> ordenVertices = new ArrayList<>();
        List<int[]>   aristasMST    = new ArrayList<>();
        long comparaciones = 0;
        int costoTotal = 0;

        for (int iter = 0; iter < N; iter++) {
            
            int u = -1;
            for (int i = 0; i < N; i++) {
                comparaciones++;   // comparamos si !enMST[i]
                if (!enMST[i]) {
                    comparaciones++;  // comparamos clave
                    if (u == -1 || clave[i] < clave[u]) u = i;
                }
            }
            enMST[u] = true;
            ordenVertices.add(u);

            if (padre[u] != -1) {
                aristasMST.add(new int[]{padre[u], u, adj[padre[u]][u]});
                costoTotal += adj[padre[u]][u];
            }

            
            for (int v = 0; v < N; v++) {
                comparaciones++;   // comprobamos adyacencia y enMST
                if (adj[u][v] != 0 && !enMST[v]) {
                    comparaciones++;   // comparamos pesos
                    if (adj[u][v] < clave[v]) {
                        clave[v] = adj[u][v];
                        padre[v] = u;
                    }
                }
            }
        }

        System.out.println("\n=== RESULTADOS DE PRIM ===");
        System.out.println("Orden de selección de vértices: " + ordenVertices);
        System.out.println("\nAristas del MST:");
        for (int[] e : aristasMST)
            System.out.printf("  (%d) -- (%d)   peso: %d%n", e[0], e[1], e[2]);
        System.out.println("\nCosto total: " + costoTotal);
        System.out.println("Comparaciones de peso realizadas: " + comparaciones);
    }
}
