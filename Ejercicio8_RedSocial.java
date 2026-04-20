import java.util.*;

public class Ejercicio8_RedSocial {

    // Grafo no dirigido: mapa de usuario → lista de amigos
    private Map<String, Set<String>> grafo = new HashMap<>();

    public static void main(String[] args) {
        Ejercicio8_RedSocial red = new Ejercicio8_RedSocial();

        // Construir red social de ejemplo
        red.agregarAmistad("Alice", "Bob");
        red.agregarAmistad("Alice", "Carol");
        red.agregarAmistad("Bob",   "David");
        red.agregarAmistad("Bob",   "Eve");
        red.agregarAmistad("Carol", "Frank");
        red.agregarAmistad("David", "Grace");
        red.agregarAmistad("Eve",   "Heidi");
        red.agregarAmistad("Frank", "Ivan");
        red.agregarAmistad("Grace", "Judy");

        System.out.println("=== RED SOCIAL ===");
        red.mostrarRed();

        System.out.println("\n=== RECOMENDACIONES ===");
        System.out.println("Recomendaciones para Alice: " + red.recomendarAmigos("Alice"));
        System.out.println("Recomendaciones para Bob:   " + red.recomendarAmigos("Bob"));

        System.out.println("\n=== RUTAS MÁS CORTAS ===");
        red.rutaMasCorta("Alice", "Grace");
        red.rutaMasCorta("Alice", "Judy");
        red.rutaMasCorta("Bob",   "Frank");
        red.rutaMasCorta("Alice", "Ivan");
    }

    void agregarAmistad(String u, String v) {
        grafo.computeIfAbsent(u, k -> new HashSet<>()).add(v);
        grafo.computeIfAbsent(v, k -> new HashSet<>()).add(u);
    }

    void mostrarRed() {
        for (Map.Entry<String, Set<String>> e : grafo.entrySet())
            System.out.println("  " + e.getKey() + " → " + e.getValue());
    }

    /**
     * Devuelve usuarios a 2 saltos (amigos de amigos), excluyendo
     * al propio usuario y a sus amigos directos.
     */
    Set<String> recomendarAmigos(String usuario) {
        if (!grafo.containsKey(usuario)) return Collections.emptySet();
        Set<String> amigosDirectos = grafo.get(usuario);
        Set<String> recomendados   = new HashSet<>();
        for (String amigo : amigosDirectos) {
            for (String candidato : grafo.getOrDefault(amigo, Collections.emptySet())) {
                if (!candidato.equals(usuario) && !amigosDirectos.contains(candidato))
                    recomendados.add(candidato);
            }
        }
        return recomendados;
    }

    /**
     * BFS para encontrar el camino más corto (mínimo número de conexiones).
     */
    void rutaMasCorta(String u1, String u2) {
        if (!grafo.containsKey(u1) || !grafo.containsKey(u2)) {
            System.out.println("Uno o ambos usuarios no existen.");
            return;
        }
        Map<String, String> previo = new HashMap<>();
        Queue<String> cola = new LinkedList<>();
        Set<String>   vis  = new HashSet<>();

        cola.add(u1);
        vis.add(u1);
        previo.put(u1, null);
        boolean encontrado = false;

        while (!cola.isEmpty() && !encontrado) {
            String actual = cola.poll();
            for (String vecino : grafo.getOrDefault(actual, Collections.emptySet())) {
                if (!vis.contains(vecino)) {
                    vis.add(vecino);
                    previo.put(vecino, actual);
                    if (vecino.equals(u2)) { encontrado = true; break; }
                    cola.add(vecino);
                }
            }
        }

        System.out.print("Ruta " + u1 + " → " + u2 + ": ");
        if (!encontrado) {
            System.out.println("No existe conexión.");
            return;
        }
        List<String> ruta = new ArrayList<>();
        for (String cur = u2; cur != null; cur = previo.get(cur)) ruta.add(cur);
        Collections.reverse(ruta);
        System.out.println(String.join(" → ", ruta) +
                "  (" + (ruta.size() - 1) + " conexiones)");
    }

    public Map<String, Set<String>> getGrafo() {
        return grafo;
    }

    public void setGrafo(Map<String, Set<String>> grafo) {
        this.grafo = grafo;
    }
}
