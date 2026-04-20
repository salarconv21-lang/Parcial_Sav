import java.util.*;

public class Ejercicio7_Warshall {

    // Vértices: A=0, B=1, C=2, D=3, E=4, F=5
    static final int N = 6;
    static final String[] nombres = {"A","B","C","D","E","F"};

    // Grafo dirigido (adj[i][j] = true si existe arista i→j)
    static boolean[][] adj = {
        // A       B       C       D       E       F
        { false,  true,  false,  false,  false,  false },  // A
        { false,  false,  true,  false,  false,  false },  // B
        {  true,  false,  false,  false,  false,  false },  // C  (A↔B↔C forma un CFC)
        { false,  false,  false,  false,   true,  false },  // D
        { false,  false,  false,  false,  false,   true },  // E
        { false,  false,  false,   true,  false,  false },  // F  (D↔E↔F forma otro CFC)
    };

    public static void main(String[] args) {
        boolean[][] R = warshall();

        System.out.println("=== MATRIZ DE ALCANZABILIDAD (Warshall) ===");
        System.out.print("   ");
        for (String n : nombres) System.out.printf("%4s", n);
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.printf("%s: ", nombres[i]);
            for (int j = 0; j < N; j++) System.out.printf("%4s", R[i][j] ? "1" : "0");
            System.out.println();
        }

        // Verificar conectividad fuerte: R[i][j] y R[j][i] deben ser true para todo par i≠j
        boolean fuerteConexo = true;
        for (int i = 0; i < N && fuerteConexo; i++)
            for (int j = 0; j < N && fuerteConexo; j++)
                if (i != j && (!R[i][j] || !R[j][i])) fuerteConexo = false;

        System.out.println("\n=== ANÁLISIS DE CONECTIVIDAD ===");
        if (fuerteConexo) {
            System.out.println("El grafo ES fuertemente conexo.");
        } else {
            System.out.println("El grafo NO es fuertemente conexo.");
            System.out.println("Calculando Componentes Fuertemente Conexos (CFC)...\n");
            List<List<Integer>> cfcs = obtenerCFCs(R);
            int idx = 1;
            for (List<Integer> cfc : cfcs) {
                System.out.print("CFC" + idx + ": [");
                List<String> ns = new ArrayList<>();
                for (int v : cfc) ns.add(nombres[v]);
                System.out.print(String.join(", ", ns));
                System.out.println("]");
                idx++;
            }
        }
    }

    static boolean[][] warshall() {
        boolean[][] R = new boolean[N][N];
        // Copiar adyacencia e incluir reflexividad
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                R[i][j] = adj[i][j];
        for (int i = 0; i < N; i++) R[i][i] = true;

        // Warshall
        for (int k = 0; k < N; k++)
            for (int i = 0; i < N; i++)
                for (int j = 0; j < N; j++)
                    R[i][j] = R[i][j] || (R[i][k] && R[k][j]);
        return R;
    }

    // Dos vértices están en el mismo CFC si R[i][j] && R[j][i]
    static List<List<Integer>> obtenerCFCs(boolean[][] R) {
        boolean[] asignado = new boolean[N];
        List<List<Integer>> cfcs = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            if (asignado[i]) continue;
            List<Integer> cfc = new ArrayList<>();
            cfc.add(i);
            asignado[i] = true;
            for (int j = i + 1; j < N; j++) {
                if (!asignado[j] && R[i][j] && R[j][i]) {
                    cfc.add(j);
                    asignado[j] = true;
                }
            }
            cfcs.add(cfc);
        }
        return cfcs;
    }
}
