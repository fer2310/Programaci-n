public class Grafo {

    // Atributos de la clase Grafo:
    // M[][] es la matriz de adyacencia (0 = sin conexion, otro valor = peso de la arista)
    // numNodos es el total de nodos (el usuario los maneja del 1 a numNodos)
    // tipo es true para digrafo (dirigido) y false para grafo no dirigido
    private int[][] M;
    private int numNodos;
    private boolean tipo;

    // Constructor: inicializa numNodos, tipo y crea la matriz M de tamano numNodos x numNodos en ceros
    public Grafo(int numNodos, boolean tipo) {
        this.numNodos = numNodos;
        this.tipo = tipo;
        this.M = new int[numNodos][numNodos];
    }

    // Verifica que el nodo este dentro del rango permitido (de 1 hasta numNodos)
    private boolean nodoValido(int nodo) {
        return nodo >= 1 && nodo <= numNodos;
    }

    // Inserta una arista entre x e y con peso dado
    public void insertarArista(int x, int y, int peso) {
        // Condicion if para evitar accesos fuera de rango si el usuario pone un nodo invalido
        if (!nodoValido(x) || !nodoValido(y)) {
            System.out.println("Error: Nodos fuera de rango (usa nodos del 1 al " + numNodos + ").");
            return;
        }
        // El 0 representa que no hay conexion; se pide usar otro valor como 1 si no es ponderado
        if (peso == 0) {
            System.out.println("Aviso: El peso 0 indica sin conexion; usa otro valor (ej. 1).");
            return;
        }

        // Se resta 1 porque en Java los arreglos empiezan en indice 0 y el usuario ingresa desde 1
        int i = x - 1;
        int j = y - 1;

        M[i][j] = peso; // Asigna el peso de i hacia j

        // Si no es digrafo (!tipo), la arista es bidireccional y tambien se asigna en M[j][i]
        if (!tipo) {
            M[j][i] = peso;
        }
    }

    // Inserta un conjunto de aristas: pide numA y usa un ciclo for de 0 a numA - 1
    public void insertarConjuntoAristas(java.util.Scanner sc) {
        System.out.print("¿Cuantas aristas deseas insertar? (ej. 3): ");
        int numA = sc.nextInt();

        for (int k = 0; k < numA; k++) { // Repite numA veces, sumando 1 a k en cada vuelta
            System.out.println("\n--- Arista " + (k + 1) + " ---");
            System.out.print("Nodo origen (ej. 1): ");
            int x = sc.nextInt();
            System.out.print("Nodo destino (ej. 2): ");
            int y = sc.nextInt();
            System.out.print("Peso (ej. 5, o 1 si no es ponderado): ");
            int peso = sc.nextInt();

            insertarArista(x, y, peso); // Llama a insertarArista para cada arista pedida
        }
    }

    // Borra una arista colocando 0 en la matriz
    public void borrarArista(int x, int y) {
        if (!nodoValido(x) || !nodoValido(y)) {
            System.out.println("Error: Nodos fuera de rango (usa nodos del 1 al " + numNodos + ").");
            return;
        }

        int i = x - 1;
        int j = y - 1;

        M[i][j] = 0; // Elimina conexion de i a j
        if (!tipo) { // Si es grafo no dirigido, tambien elimina la de j a i
            M[j][i] = 0;
        }
        System.out.println("Arista eliminada correctamente.");
    }

    // Consulta el peso entre x e y; si vale 0, indica que no estan conectados
    public void obtenerPeso(int x, int y) {
        if (!nodoValido(x) || !nodoValido(y)) {
            System.out.println("Error: Nodos fuera de rango (usa nodos del 1 al " + numNodos + ").");
            return;
        }

        int peso = M[x - 1][y - 1];
        if (peso == 0) {
            System.out.println("Los nodos " + x + " y " + y + " no estan conectados.");
        } else {
            System.out.println("El peso entre " + x + " y " + y + " es: " + peso);
        }
    }

    // Calcula el grado de salida y entrada si es digrafo, o el grado total si es no dirigido
    public void obtenerGradoNodo(int x) {
        if (!nodoValido(x)) {
            System.out.println("Error: Nodo fuera de rango (usa nodos del 1 al " + numNodos + ").");
            return;
        }

        int idx = x - 1;

        if (tipo) { // Digrafo: cuenta salidas en la fila idx y entradas en la columna idx
            int gradoSalida = 0;
            int gradoEntrada = 0;

            for (int i = 0; i < numNodos; i++) {
                if (M[idx][i] != 0) gradoSalida++;
                if (M[i][idx] != 0) gradoEntrada++;
            }
            System.out.println("Nodo " + x + " -> Grado de salida: " + gradoSalida
                    + ", Grado de entrada: " + gradoEntrada);
        } else { // Grafo no dirigido: suma conexiones (y suma doble si idx == i por ser lazo)
            int grado = 0;
            for (int i = 0; i < numNodos; i++) {
                if (M[idx][i] != 0) {
                    grado++;
                    if (idx == i) grado++;
                }
            }
            System.out.println("El grado del nodo " + x + " es: " + grado);
        }
    }

    // Imprime la matriz con encabezados del 1 a numNodos usando ciclos for
    public void imprimirMatrizAdyacencias() {
        System.out.println("\nMatriz de Adyacencia:");
        System.out.print("    ");
        for (int i = 1; i <= numNodos; i++) { // Imprime encabezados de columna del 1 a numNodos
            System.out.printf("%4d", i);
        }
        System.out.println();

        for (int i = 0; i < numNodos; i++) { // Recorre cada fila (de 0 a numNodos - 1)
            System.out.printf("%2d |", (i + 1)); // Muestra el numero de fila empezando en 1
            for (int j = 0; j < numNodos; j++) { // Recorre cada columna de esa fila
                System.out.printf("%4d", M[i][j]); // Imprime el valor de la celda
            }
            System.out.println();
        }
    }

    // Algoritmo de Dijkstra: calcula la longitud minima y la ruta de origen a destino
    public void Dijkstra(int origen, int destino) {
        if (!nodoValido(origen) || !nodoValido(destino)) {
            System.out.println("Error: Nodos fuera de rango (usa nodos del 1 al " + numNodos + ").");
            return;
        }

        int ini = origen - 1;
        int fin = destino - 1;

        int[] dist = new int[numNodos];          // Menor distancia acumulada desde ini
        boolean[] visitado = new boolean[numNodos]; // Marca si ya se fijo la distancia minima del nodo
        int[] previo = new int[numNodos];        // Guarda el nodo anterior para reconstruir el camino

        // Ciclo for para inicializar distancias en "infinito" (Integer.MAX_VALUE), visitados en false y previo en -1
        for (int i = 0; i < numNodos; i++) {
            dist[i] = Integer.MAX_VALUE;
            visitado[i] = false;
            previo[i] = -1;
        }
        dist[ini] = 0; // Distancia del nodo inicial a si mismo es 0

        // Ciclo principal de Dijkstra: repite hasta numNodos pasos
        for (int paso = 0; paso < numNodos; paso++) {
            int u = -1;
            int minDist = Integer.MAX_VALUE;

            // Busca el nodo "i" no visitado con menor distancia acumulada
            for (int i = 0; i < numNodos; i++) {
                if (!visitado[i] && dist[i] < minDist) {
                    minDist = dist[i];
                    u = i;
                }
            }

            if (u == -1) break; // Si no hay mas nodos alcanzables, termina
            visitado[u] = true; // Marca a u como visitado

            // Revisa vecinos "v" de u para ver si pasar por u da una distancia menor
            for (int v = 0; v < numNodos; v++) {
                if (!visitado[v] && M[u][v] != 0 && dist[u] != Integer.MAX_VALUE) {
                    if (M[u][v] < 0) {
                        System.out.println("Aviso: Dijkstra requiere pesos no negativos.");
                        return;
                    }
                    int nuevaDist = dist[u] + M[u][v]; // Suma distancia a u + peso de u a v
                    if (nuevaDist < dist[v]) { // Compara contra la mejor distancia conocida para v
                        dist[v] = nuevaDist; // Actualiza distancia minima
                        previo[v] = u; // Guarda de donde vino
                    }
                }
            }
        }

        if (dist[fin] == Integer.MAX_VALUE) {
            System.out.println("No existe camino entre el nodo " + origen + " y el nodo " + destino + ".");
        } else {
            System.out.println("Longitud minima de " + origen + " a " + destino + ": " + dist[fin]);
            System.out.print("Ruta: ");
            imprimirRuta(previo, fin);
            System.out.println();
        }
    }

    // Imprime la ruta en orden desde el inicio hasta el destino usando el arreglo previo[]
    private void imprimirRuta(int[] previo, int actual) {
        if (actual == -1) return;
        imprimirRuta(previo, previo[actual]);
        System.out.print((actual + 1) + " "); // Suma 1 para mostrar el nodo desde 1
    }

    // Algoritmo de Prim: calcula el Arbol de Expansion Minima (MST)
    public void Prim() {
        if (numNodos <= 0) {
            System.out.println("El grafo no tiene nodos.");
            return;
        }
        if (tipo) {
            System.out.println("Aviso: El algoritmo de Prim esta definido para grafos no dirigidos.");
        }

        int[] padre = new int[numNodos];        // Guarda con que nodo se conecta cada vertice en el MST
        int[] key = new int[numNodos];          // Guarda el menor peso para unir cada vertice al MST
        boolean[] enMST = new boolean[numNodos]; // Indica (true/false) si el nodo ya esta dentro del MST

        // Inicializa key en infinito, enMST en false y padre en -1
        for (int i = 0; i < numNodos; i++) {
            key[i] = Integer.MAX_VALUE;
            enMST[i] = false;
            padre[i] = -1;
        }

        key[0] = 0; // Inicia el MST desde el primer nodo (indice 0 = nodo 1)

        // Un arbol de numNodos vertices tiene numNodos - 1 aristas; este for agrega una arista por vuelta
        for (int count = 0; count < numNodos - 1; count++) {
            int u = -1;
            int minKey = Integer.MAX_VALUE;

            // Busca el nodo "v" que NO este en el MST (!enMST[v]) y tenga el menor peso en key[v]
            for (int v = 0; v < numNodos; v++) {
                if (!enMST[v] && key[v] < minKey) {
                    minKey = key[v];
                    u = v;
                }
            }

            if (u == -1) {
                System.out.println("El grafo no es conexo: no se puede formar un arbol de expansion completo.");
                return;
            }

            enMST[u] = true; // Agrega el nodo u al MST

            // Revisa vecinos v de u:
            // M[u][v] != 0 -> existe conexion entre u y v
            // !enMST[v] -> el nodo v aun no esta en el MST (evita ciclos)
            // M[u][v] < key[v] -> este peso es menor al menor peso que v tenia guardado
            for (int v = 0; v < numNodos; v++) {
                if (M[u][v] != 0 && !enMST[v] && M[u][v] < key[v]) {
                    padre[v] = u;
                    key[v] = M[u][v];
                }
            }
        }

        int pesoTotal = 0;
        System.out.println("\n--- Arbol de Expansion Minima (Prim) ---");
        System.out.println("Arista\t\tPeso");
        // Recorre de i = 1 hasta numNodos - 1 y acumula en pesoTotal la suma de key[i]
        for (int i = 1; i < numNodos; i++) {
            System.out.println((padre[i] + 1) + " - " + (i + 1) + "\t\t" + key[i]);
            pesoTotal += key[i];
        }
        System.out.println("Peso total del arbol: " + pesoTotal);
    }
}