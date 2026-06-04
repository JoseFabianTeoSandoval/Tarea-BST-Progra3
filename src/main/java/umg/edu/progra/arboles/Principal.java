package umg.edu.progra.arboles;

/**
 * Clase principal que demuestra el uso del Arbol Binario de Busqueda (BST)
 * implementado manualmente, sin usar librerias como java.util.
 *
 * Ejecucion sugerida:
 *   1. mvn compile
 *   2. mvn exec:java -Dexec.mainClass="umg.edu.progra.arboles.Principal"
 *
 * @author Walter Cordova
 */
public class Principal {

    public static void main(String[] args) {

        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        /*
         * Insertamos estos valores para formar el siguiente BST:
         *
         *               50
         *              /  \
         *            30    70
         *           /  \   / \
         *          20  40 60  80
         *         /
         *        10
         */
        int[] valores = { 50, 30, 70, 20, 40, 60, 80, 10 };
        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.println("===== Arbol Binario de Busqueda =====");
        System.out.println("Tamanio: " + arbol.tamanio());
        System.out.println("Altura:  " + arbol.altura());
        System.out.println("Minimo:  " + arbol.minimo());
        System.out.println("Maximo:  " + arbol.maximo());
        System.out.println("Hojas:   " + arbol.contarHojas());
        System.out.println("Problemas");
        System.out.println("Contar nodos: " + arbol.contarNodos());
        System.out.println("Balanceado: " + arbol.esBalanceado());
        System.out.println("BST Valido: " + arbol.esBSTValido());

        ArbolBinarioBusqueda arbolRoto = new ArbolBinarioBusqueda();
        arbolRoto.insertar(50);
        arbolRoto.insertar(30);
        arbolRoto.insertar(70);
        arbolRoto.romperBST();

        System.out.println("BST Valido despues de romperlo: " + arbolRoto.esBSTValido());
        System.out.println("\nProblema 4 (LCA)");
        System.out.println("LCA(10,40): " + arbol.ancestroComunMasBajo(10,40));
        System.out.println("LCA(10,80): " + arbol.ancestroComunMasBajo(10,80));
        System.out.println("LCA(60,80): " + arbol.ancestroComunMasBajo(60,80));

        System.out.println("\n--- Representacion visual (rotada 90 grados) ---");
        arbol.imprimirArbol();

        System.out.println("\n--- Recorridos ---");
        System.out.print("InOrden    (ascendente): ");
        arbol.inOrden();

        System.out.print("PreOrden   (raiz primero): ");
        arbol.preOrden();

        System.out.print("PostOrden  (raiz al final): ");
        arbol.postOrden();

        System.out.print("Por niveles (BFS):         ");
        arbol.recorridoPorNiveles();

        System.out.println("\n--- Busquedas ---");
        System.out.println("Contiene 40? " + arbol.contiene(40));
        System.out.println("Contiene 99? " + arbol.contiene(99));
        
        System.out.println("\nPrueba Balanceo");
        ArbolBinarioBusqueda desbalanceado = new ArbolBinarioBusqueda();
        desbalanceado.insertar(1);
        desbalanceado.insertar(2);
        desbalanceado.insertar(3);
        desbalanceado.insertar(4);
        desbalanceado.insertar(5);
        System.out.println("Arbol 1-2-3-4-5 balanceado? "+ desbalanceado.esBalanceado());
        
        ArbolBinarioBusqueda arbolInvertido = new ArbolBinarioBusqueda();
        arbolInvertido.insertar(50);
        arbolInvertido.insertar(30);
        arbolInvertido.insertar(70);
        arbolInvertido.insertar(20);
        arbolInvertido.insertar(40);
        arbolInvertido.insertar(60);
        arbolInvertido.insertar(80);
        arbolInvertido.insertar(10);
        System.out.println("\nProblema 5 (Invertir)");
        System.out.println("Arbol original:");
        arbolInvertido.imprimirArbol();
        System.out.print("InOrden original: ");
        arbolInvertido.inOrden();
        arbolInvertido.invertir();
        System.out.println("\nArbol invertido:");
        arbolInvertido.imprimirArbol();
        System.out.print("InOrden invertido: ");
        arbolInvertido.inOrden();
        
        System.out.println("\nExtra 2 (Rango Ordenado)");
        System.out.print("Valores entre 25 y 75: ");
        arbol.imprimirRangoOrdenado(25, 75);

        System.out.println("\n--- Eliminacion ---");
        System.out.println("Eliminando 20 (nodo con 1 hijo)...");
        arbol.eliminar(20);
        System.out.print("InOrden tras eliminar 20: ");
        arbol.inOrden();

        System.out.println("Eliminando 30 (nodo con 2 hijos)...");
        arbol.eliminar(30);
        System.out.print("InOrden tras eliminar 30: ");
        arbol.inOrden();

        System.out.println("Eliminando 50 (raiz)...");
        arbol.eliminar(50);
        System.out.print("InOrden tras eliminar la raiz: ");
        arbol.inOrden();

        System.out.println("\n--- Estado final ---");
        arbol.imprimirArbol();
        System.out.println("Tamanio final: " + arbol.tamanio());
        System.out.println("Altura final:  " + arbol.altura());

        /*
         * Ejercicios
         *
         *  1. Implementar un metodo que devuelva la cantidad TOTAL de nodos
         *     usando recursividad (sin usar el campo 'tamanio').
         *  2. Implementar un metodo 'esBalanceado()' que indique si el arbol
         *     esta balanceado (diferencia de alturas <= 1 en cada nodo).
         *  3. Implementar 'esBSTValido()' que verifique que el arbol cumple
         *     la propiedad de BST recorriendo los nodos.
         *  4. Implementar un metodo para encontrar el ancestro comun mas
         *     bajo (LCA) entre dos valores.
         *  5. Implementar la inversion del arbol (espejo).
         */
    }
}
