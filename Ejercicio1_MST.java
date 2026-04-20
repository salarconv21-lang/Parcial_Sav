import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Ejercicio1_MST {

    static final int N = 10;
    static int[][] adj = new int[N][N];

    public static void main(String[] args) {
        generarGrafo();
        mostrarMatriz();

        List<int[]> mstPrim   = prim();
        List<int[]> mstKruskal = kruskal();

        int costoPrim    = mstPrim.stream().mapToInt(e -> e[2]).sum();
        int costoKruskal = mstKruskal.stream().mapToInt(e -> e[2]).sum();

        System.out.println("\n=== PRIM ===");
        imprimirMST(mstPrim);
        System.out.println("Costo total Prim: " + costoPrim);

        System.out.println("\n=== KRUSKAL ===");
        imprimirMST(mstKruskal);
        System.out.println("Costo total Kruskal: " + costoKruskal);

        System.out.println("\n=== VERIFICACIÓN ===");
        verificarDiferencias(mstPrim, mstKruskal);
    }

    
    static void generarGrafo() {
        Random rnd = new Random(42);

        List<Integer> visitados = new ArrayList<>();
        visitados.add(0);
        List<Integer> restantes = new ArrayList<>();
        for (int i = 1; i < N; i++) restantes.add(i);

        while (!restantes.isEmpty()) {
            int u = visitados.get(rnd.nextInt(visitados.size()));
            int v = restantes.remove(rnd.nextInt(restantes.size()));
            int w = rnd.nextInt(100) + 1;
            adj[u][v] = w;
            adj[v][u] = w;
            visitados.add(v);
        }

        for (int i = 0; i < 15; i++) {
            int u = rnd.nextInt(N);
            int v = rnd.nextInt(N);
            if (u != v && adj[u][v] == 0) {
                int w = rnd.nextInt(100) + 1;
                adj[u][v] = w;
                adj[v][u] = w;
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


    static List<int[]> prim() {
        boolean[] enMST = new boolean[N];
        int[] clave    = new int[N];
        int[] padre    = new int[N];
        Arrays.fill(clave, Integer.MAX_VALUE);
        Arrays.fill(padre, -1);
        clave[0] = 0;

        for (int iter = 0; iter < N; iter++) {
            int u = minKey(clave, enMST);
            enMST[u] = true;
            for (int v = 0; v < N; v++) {
                if (adj[u][v] != 0 && !enMST[v] && adj[u][v] < clave[v]) {
                    clave[v] = adj[u][v];
                    padre[v] = u;
                }
            }
        }
        List<int[]> aristas = new ArrayList<>();
        for (int i = 1; i < N; i++)
            aristas.add(new int[]{padre[i], i, adj[padre[i]][i]});
        return aristas;
    }

    static int minKey(int[] clave, boolean[] enMST) {
        int min = Integer.MAX_VALUE, idx = -1;
        for (int i = 0; i < N; i++)
            if (!enMST[i] && clave[i] < min) { min = clave[i]; idx = i; }
        return idx;
    }


    static List<int[]> kruskal() {
        List<int[]> aristas = new ArrayList<>();
        for (int i = 0; i < N; i++)
            for (int j = i + 1; j < N; j++)
                if (adj[i][j] != 0) aristas.add(new int[]{i, j, adj[i][j]});
        aristas.sort(Comparator.comparingInt(e -> e[2]));

        int[] parent = new int[N];
        for (int i = 0; i < N; i++) parent[i] = i;

        List<int[]> mst = new ArrayList<>();
        for (int[] e : aristas) {
            int pu = find(parent, e[0]);
            int pv = find(parent, e[1]);
            if (pu != pv) {
                mst.add(e);
                parent[pu] = pv;
                if (mst.size() == N - 1) break;
            }
        }
        return mst;
    }

    static int find(int[] parent, int x) {
        while (parent[x] != x) x = parent[x] = parent[parent[x]];
        return x;
    }

    static void imprimirMST(List<int[]> mst) {
        for (int[] e : mst)
            System.out.printf("  Arista (%d - %d)  peso: %d%n", e[0], e[1], e[2]);
    }

    static void verificarDiferencias(List<int[]> mstP, List<int[]> mstK) {
        Set<String> setP = new HashSet<>(), setK = new HashSet<>();
        for (int[] e : mstP) setP.add(Math.min(e[0],e[1])+"-"+Math.max(e[0],e[1]));
        for (int[] e : mstK) setK.add(Math.min(e[0],e[1])+"-"+Math.max(e[0],e[1]));

        if (setP.equals(setK)) {
            System.out.println("✔ Ambos MST contienen exactamente las mismas aristas.");
        } else {
            System.out.println("✘ Los MST difieren:");
            Set<String> soloEnPrim = new HashSet<>(setP); soloEnPrim.removeAll(setK);
            Set<String> soloEnKruskal = new HashSet<>(setK); soloEnKruskal.removeAll(setP);
            if (!soloEnPrim.isEmpty())    System.out.println("  Solo en Prim:    " + soloEnPrim);
            if (!soloEnKruskal.isEmpty()) System.out.println("  Solo en Kruskal: " + soloEnKruskal);
        }
    }
}
