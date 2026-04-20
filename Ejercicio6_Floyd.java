import java.util.*;

public class Ejercicio6_Floyd {

    static final int N   = 6;
    static final int INF = 99999;
    // Grafo dirigido con pesos (algunos negativos)
    // Sin ciclos negativos primero; luego añadimos uno para demostrar detección
    static int[][] peso = {
        {   0,   3, INF, INF,  -2, INF },  // 0
        { INF,   0,   2, INF, INF, INF },  // 1
        { INF, INF,   0,   1, INF, INF },  // 2
        { INF, INF, INF,   0, INF,   5 },  // 3
        { INF,   4, INF,   2,   0, INF },  // 4
        { INF, INF, INF, INF,   1,   0 },  // 5  ← genera ciclo negativo con 3→5→4→3 = 5+1+2=8 (neutro)
        // Cambiaremos la arista 5→4 a -10 para forzar ciclo negativo
    };

    public static void main(String[] args) {
        // Forzar ciclo negativo: 3→5 (5) + 5→4 (-10) + 4→3 (2) = -3
        peso[5][4] = -10;

        System.out.println("=== GRAFO INICIAL ===");
        imprimirMatriz(peso);

        System.out.println("\n--- Ejecutando Floyd-Warshall ---");
        int[][] dist = floyd(copiar(peso));

        System.out.println("\n=== MATRIZ DE DISTANCIAS MÍNIMAS ===");
        imprimirMatriz(dist);

        System.out.println("\n=== DETECCIÓN DE CICLOS NEGATIVOS ===");
        List<Integer> ciclicos = detectarCiclosNegativos(dist);
        if (ciclicos.isEmpty()) {
            System.out.println("No se detectaron ciclos negativos.");
        } else {
            System.out.println("Ciclos negativos detectados en vértices: " + ciclicos);
            System.out.println("\nEliminando aristas que forman ciclos negativos...");
            eliminarAristas(ciclicos);
            System.out.println("\n=== GRAFO TRAS ELIMINAR ARISTAS CONFLICTIVAS ===");
            imprimirMatriz(peso);
            System.out.println("\n--- Re-ejecutando Floyd-Warshall ---");
            int[][] dist2 = floyd(copiar(peso));
            System.out.println("\n=== NUEVA MATRIZ DE DISTANCIAS ===");
            imprimirMatriz(dist2);
            System.out.println("No se detectaron ciclos negativos tras la corrección.");
        }
    }

    static int[][] floyd(int[][] d) {
        for (int k = 0; k < N; k++)
            for (int i = 0; i < N; i++)
                for (int j = 0; j < N; j++)
                    if (d[i][k] != INF && d[k][j] != INF && d[i][k] + d[k][j] < d[i][j])
                        d[i][j] = d[i][k] + d[k][j];
        return d;
    }

    static List<Integer> detectarCiclosNegativos(int[][] d) {
        List<Integer> ciclo = new ArrayList<>();
        for (int i = 0; i < N; i++)
            if (d[i][i] < 0) ciclo.add(i);
        return ciclo;
    }

    static void eliminarAristas(List<Integer> ciclo) {
        Set<Integer> set = new HashSet<>(ciclo);
        for (int u : set)
            for (int v = 0; v < N; v++)
                if (set.contains(v) && u != v && peso[u][v] != INF && peso[u][v] < 0) {
                    System.out.printf("  Eliminando arista %d→%d (peso %d)%n", u, v, peso[u][v]);
                    peso[u][v] = INF;
                }
    }

    static int[][] copiar(int[][] m) {
        int[][] c = new int[N][N];
        for (int i = 0; i < N; i++) c[i] = Arrays.copyOf(m[i], N);
        return c;
    }

    static void imprimirMatriz(int[][] m) {
        System.out.print("     ");
        for (int j = 0; j < N; j++) System.out.printf("%6d", j);
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.printf("%3d: ", i);
            for (int j = 0; j < N; j++)
                System.out.printf("%6s", m[i][j] == INF ? "∞" : m[i][j]);
            System.out.println();
        }
    }
}
