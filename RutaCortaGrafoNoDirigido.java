import java.util.*;

public class RutaCortaGrafoNoDirigido {

    private Map<Integer, List<Integer>> grafo = new HashMap<>();

    public void agregarArista(int origen, int destino) {

        grafo.putIfAbsent(origen, new ArrayList<>());
        grafo.putIfAbsent(destino, new ArrayList<>());

        grafo.get(origen).add(destino);
        grafo.get(destino).add(origen);
    }

    public void rutaMasCorta(int inicio, int fin) {

        Queue<Integer> cola = new LinkedList<>();
        Map<Integer, Integer> padre = new HashMap<>();
        Set<Integer> visitados = new HashSet<>();

        cola.add(inicio);
        visitados.add(inicio);
        padre.put(inicio, -1);

        while (!cola.isEmpty()) {

            int actual = cola.poll();

            if (actual == fin) {
                break;
            }

            for (int vecino : grafo.get(actual)) {

                if (!visitados.contains(vecino)) {

                    visitados.add(vecino);
                    padre.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }

        if (!padre.containsKey(fin)) {
            System.out.println("No existe ruta.");
            return;
        }

        List<Integer> ruta = new ArrayList<>();
        int actual = fin;

        while (actual != -1) {
            ruta.add(actual);
            actual = padre.get(actual);
        }

        Collections.reverse(ruta);

        System.out.println("Ruta más corta: " + ruta);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RutaCortaGrafoNoDirigido grafo = new RutaCortaGrafoNoDirigido();

        System.out.print("Cantidad de aristas: ");
        int aristas = sc.nextInt();

        for (int i = 0; i < aristas; i++) {

            System.out.print("Nodo origen: ");
            int origen = sc.nextInt();

            System.out.print("Nodo destino: ");
            int destino = sc.nextInt();

            grafo.agregarArista(origen, destino);
        }

        System.out.print("Nodo inicial: ");
        int inicio = sc.nextInt();

        System.out.print("Nodo final: ");
        int fin = sc.nextInt();

        grafo.rutaMasCorta(inicio, fin);

        sc.close();
    }
}