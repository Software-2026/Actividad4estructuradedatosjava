import java.util.Scanner;

class NodoAVL {

    int dato;
    int altura;

    NodoAVL izquierda;
    NodoAVL derecha;

    public NodoAVL(int dato) {
        this.dato = dato;
        altura = 1;
    }
}

public class ArbolAVL {

    NodoAVL raiz;

    // Obtener altura
    int altura(NodoAVL nodo) {

        if (nodo == null) {
            return 0;
        }

        return nodo.altura;
    }

    // Obtener balance
    int obtenerBalance(NodoAVL nodo) {

        if (nodo == null) {
            return 0;
        }

        return altura(nodo.izquierda) - altura(nodo.derecha);
    }

    // Rotación derecha
    NodoAVL rotarDerecha(NodoAVL y) {

        NodoAVL x = y.izquierda;
        NodoAVL t2 = x.derecha;

        x.derecha = y;
        y.izquierda = t2;

        y.altura = Math.max(altura(y.izquierda), altura(y.derecha)) + 1;
        x.altura = Math.max(altura(x.izquierda), altura(x.derecha)) + 1;

        return x;
    }

    // Rotación izquierda
    NodoAVL rotarIzquierda(NodoAVL x) {

        NodoAVL y = x.derecha;
        NodoAVL t2 = y.izquierda;

        y.izquierda = x;
        x.derecha = t2;

        x.altura = Math.max(altura(x.izquierda), altura(x.derecha)) + 1;
        y.altura = Math.max(altura(y.izquierda), altura(y.derecha)) + 1;

        return y;
    }

    // Insertar nodo
    NodoAVL insertar(NodoAVL nodo, int dato) {

        if (nodo == null) {
            return new NodoAVL(dato);
        }

        if (dato < nodo.dato) {
            nodo.izquierda = insertar(nodo.izquierda, dato);
        } else if (dato > nodo.dato) {
            nodo.derecha = insertar(nodo.derecha, dato);
        } else {
            return nodo;
        }

        nodo.altura = 1 + Math.max(altura(nodo.izquierda),
                                    altura(nodo.derecha));

        int balance = obtenerBalance(nodo);

        // Caso izquierda izquierda
        if (balance > 1 && dato < nodo.izquierda.dato) {
            return rotarDerecha(nodo);
        }

        // Caso derecha derecha
        if (balance < -1 && dato > nodo.derecha.dato) {
            return rotarIzquierda(nodo);
        }

        // Caso izquierda derecha
        if (balance > 1 && dato > nodo.izquierda.dato) {

            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        // Caso derecha izquierda
        if (balance < -1 && dato < nodo.derecha.dato) {

            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    // Nodo con valor mínimo
    NodoAVL nodoMinimo(NodoAVL nodo) {

        NodoAVL actual = nodo;

        while (actual.izquierda != null) {
            actual = actual.izquierda;
        }

        return actual;
    }

    // Eliminar nodo
    NodoAVL eliminar(NodoAVL nodo, int dato) {

        if (nodo == null) {
            return nodo;
        }

        if (dato < nodo.dato) {

            nodo.izquierda = eliminar(nodo.izquierda, dato);

        } else if (dato > nodo.dato) {

            nodo.derecha = eliminar(nodo.derecha, dato);

        } else {

            // Nodo con un hijo o sin hijos
            if ((nodo.izquierda == null) || (nodo.derecha == null)) {

                NodoAVL temporal;

                if (nodo.izquierda != null) {
                    temporal = nodo.izquierda;
                } else {
                    temporal = nodo.derecha;
                }

                // Sin hijos
                if (temporal == null) {
                    nodo = null;
                } else {
                    nodo = temporal;
                }

            } else {

                // Nodo con dos hijos
                NodoAVL temporal = nodoMinimo(nodo.derecha);

                nodo.dato = temporal.dato;

                nodo.derecha = eliminar(nodo.derecha, temporal.dato);
            }
        }

        if (nodo == null) {
            return nodo;
        }

        nodo.altura = Math.max(altura(nodo.izquierda),
                               altura(nodo.derecha)) + 1;

        int balance = obtenerBalance(nodo);

        // Izquierda izquierda
        if (balance > 1 && obtenerBalance(nodo.izquierda) >= 0) {
            return rotarDerecha(nodo);
        }

        // Izquierda derecha
        if (balance > 1 && obtenerBalance(nodo.izquierda) < 0) {

            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        // Derecha derecha
        if (balance < -1 && obtenerBalance(nodo.derecha) <= 0) {
            return rotarIzquierda(nodo);
        }

        // Derecha izquierda
        if (balance < -1 && obtenerBalance(nodo.derecha) > 0) {

            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    // Buscar elemento
    boolean buscar(NodoAVL nodo, int dato) {

        if (nodo == null) {
            return false;
        }

        if (dato == nodo.dato) {
            return true;
        }

        if (dato < nodo.dato) {
            return buscar(nodo.izquierda, dato);
        }

        return buscar(nodo.derecha, dato);
    }

    // Recorrido InOrden
    void inOrden(NodoAVL nodo) {

        if (nodo != null) {

            inOrden(nodo.izquierda);

            System.out.print(nodo.dato + " ");

            inOrden(nodo.derecha);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArbolAVL arbol = new ArbolAVL();

        int opcion;

        do {

            System.out.println("\n===== MENU AVL =====");
            System.out.println("1. Insertar");
            System.out.println("2. Eliminar");
            System.out.println("3. Buscar");
            System.out.println("4. Mostrar InOrden");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:

                    System.out.print("Ingrese número a insertar: ");
                    int insertar = sc.nextInt();

                    arbol.raiz = arbol.insertar(arbol.raiz, insertar);

                    System.out.println("Elemento insertado.");
                    break;

                case 2:

                    System.out.print("Ingrese número a eliminar: ");
                    int eliminar = sc.nextInt();

                    arbol.raiz = arbol.eliminar(arbol.raiz, eliminar);

                    System.out.println("Elemento eliminado.");
                    break;

                case 3:

                    System.out.print("Ingrese número a buscar: ");
                    int buscar = sc.nextInt();

                    if (arbol.buscar(arbol.raiz, buscar)) {
                        System.out.println("Elemento encontrado.");
                    } else {
                        System.out.println("Elemento no encontrado.");
                    }

                    break;

                case 4:

                    System.out.println("Recorrido InOrden:");
                    arbol.inOrden(arbol.raiz);
                    System.out.println();

                    break;

                case 5:

                    System.out.println("Programa finalizado.");
                    break;

                default:

                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}