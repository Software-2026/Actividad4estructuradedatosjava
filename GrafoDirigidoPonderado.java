import java.util.*;

class Arista {
    int destino;
    int peso;

    public Arista(int destino, int peso) {
        this.destino = destino;
        this.peso = peso;
    }
}

public class GrafoDirigidoPonderado {

    private Map<Integer, List<Arista>> grafo = new HashMap<>();

    public void agregarArista(int origen, int destino, int peso) {

        grafo.putIfAbsent(origen, new ArrayList<>());

        grafo.get(origen).add(new Arista(destino, peso));
    }

    public void dijkstra(int inicio, int fin) {

        Map<Integer, Integer> distancia = new HashMap<>();
        Map<Integer, Integer> anterior = new HashMap<>();

        PriorityQueue<Integer> cola = new PriorityQueue<>(
                Comparator.comparingInt(distancia::get)
        );

        for (Integer nodo : grafo.keySet()) {
            distancia.put(nodo, Integer.MAX_VALUE);
        }

        distancia.put(inicio, 0);
        cola.add(inicio);

        while (!cola.isEmpty()) {

            int actual = cola.poll();

            if (!grafo.containsKey(actual)) {
                continue;
            }

            for (Arista arista : grafo.get(actual)) {

                int nuevaDistancia = distancia.get(actual) + arista.peso;

                if (!distancia.containsKey(arista.destino)
                        || nuevaDistancia < distancia.get(arista.destino)) {

                    distancia.put(arista.destino, nuevaDistancia);
                    anterior.put(arista.destino, actual);

                    cola.add(arista.destino);
                }
            }
        }

        if (!distancia.containsKey(fin)) {
            System.out.println("No existe camino.");
            return;
        }

        List<Integer> camino = new ArrayList<>();
        int actual = fin;

        while (actual != inicio) {
            camino.add(actual);
            actual = anterior.get(actual);
        }

        camino.add(inicio);

        Collections.reverse(camino);

        System.out.println("Camino más corto: " + camino);
        System.out.println("Costo total: " + distancia.get(fin));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GrafoDirigidoPonderado grafo = new GrafoDirigidoPonderado();

        System.out.print("Cantidad de aristas: ");
        int aristas = sc.nextInt();

        for (int i = 0; i < aristas; i++) {

            System.out.print("Nodo origen: ");
            int origen = sc.nextInt();

            System.out.print("Nodo destino: ");
            int destino = sc.nextInt();

            System.out.print("Peso de la arista: ");
            int peso = sc.nextInt();

            grafo.agregarArista(origen, destino, peso);
        }

        System.out.print("Nodo inicial: ");
        int inicio = sc.nextInt();

        System.out.print("Nodo final: ");
        int fin = sc.nextInt();

        grafo.dijkstra(inicio, fin);

        sc.close();
    }
}