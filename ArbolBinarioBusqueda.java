import java.util.Scanner;

class NodoABB {
    int dato;
    NodoABB izquierda, derecha;

    public NodoABB(int dato) {
        this.dato = dato;
        izquierda = derecha = null;
    }
}

public class ArbolBinarioBusqueda {

    NodoABB raiz;

    public void insertar(int dato) {
        raiz = insertarRecursivo(raiz, dato);
    }

    private NodoABB insertarRecursivo(NodoABB nodo, int dato) {

        if (nodo == null) {
            return new NodoABB(dato);
        }

        if (dato < nodo.dato) {
            nodo.izquierda = insertarRecursivo(nodo.izquierda, dato);
        } else if (dato > nodo.dato) {
            nodo.derecha = insertarRecursivo(nodo.derecha, dato);
        }

        return nodo;
    }

    public boolean buscar(int dato) {
        return buscarRecursivo(raiz, dato);
    }

    private boolean buscarRecursivo(NodoABB nodo, int dato) {

        if (nodo == null) {
            return false;
        }

        if (nodo.dato == dato) {
            return true;
        }

        if (dato < nodo.dato) {
            return buscarRecursivo(nodo.izquierda, dato);
        } else {
            return buscarRecursivo(nodo.derecha, dato);
        }
    }

    public void inOrden(NodoABB nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierda);
            System.out.print(nodo.dato + " ");
            inOrden(nodo.derecha);
        }
    }

    public void preOrden(NodoABB nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preOrden(nodo.izquierda);
            preOrden(nodo.derecha);
        }
    }

    public void postOrden(NodoABB nodo) {
        if (nodo != null) {
            postOrden(nodo.izquierda);
            postOrden(nodo.derecha);
            System.out.print(nodo.dato + " ");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        System.out.print("Cantidad de números a insertar: ");
        int cantidad = sc.nextInt();

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese número: ");
            int num = sc.nextInt();
            arbol.insertar(num);
        }

        System.out.println("\nRecorrido InOrden:");
        arbol.inOrden(arbol.raiz);

        System.out.println("\nRecorrido PreOrden:");
        arbol.preOrden(arbol.raiz);

        System.out.println("\nRecorrido PostOrden:");
        arbol.postOrden(arbol.raiz);

        System.out.print("\n\nNúmero a buscar: ");
        int buscar = sc.nextInt();

        if (arbol.buscar(buscar)) {
            System.out.println("El número sí existe en el árbol.");
        } else {
            System.out.println("El número no existe en el árbol.");
        }

        sc.close();
    }
}