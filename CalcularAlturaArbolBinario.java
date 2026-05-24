import java.util.Scanner;

class NodoAltura {
    int dato;
    NodoAltura izquierda, derecha;

    public NodoAltura(int dato) {
        this.dato = dato;
    }
}

public class CalcularAlturaArbolBinario {

    NodoAltura raiz;

    public void insertar(int dato) {
        raiz = insertarRec(raiz, dato);
    }

    private NodoAltura insertarRec(NodoAltura nodo, int dato) {

        if (nodo == null) {
            return new NodoAltura(dato);
        }

        if (dato < nodo.dato) {
            nodo.izquierda = insertarRec(nodo.izquierda, dato);
        } else {
            nodo.derecha = insertarRec(nodo.derecha, dato);
        }

        return nodo;
    }

    public int calcularAltura(NodoAltura nodo) {

        if (nodo == null) {
            return 0;
        }

        int izquierda = calcularAltura(nodo.izquierda);
        int derecha = calcularAltura(nodo.derecha);

        return Math.max(izquierda, derecha) + 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CalcularAlturaArbolBinario arbol = new CalcularAlturaArbolBinario();

        System.out.print("Cantidad de nodos: ");
        int cantidad = sc.nextInt();

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese valor: ");
            int valor = sc.nextInt();
            arbol.insertar(valor);
        }

        int altura = arbol.calcularAltura(arbol.raiz);

        System.out.println("La altura del árbol es: " + altura);

        sc.close();
    }
}