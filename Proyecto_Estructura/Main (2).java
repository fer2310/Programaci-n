import java.util.Scanner; // Importa Scanner para leer datos que el usuario escriba en consola

public class Main {
    // Scanner estatico compartido: se crea una sola vez para no pasarlo como parametro a cada rato
    static Scanner sc = new Scanner(System.in);

    // Metodo "s" (atajo): pide un entero y evita que el programa truene si ponen letras
    // Usa un ciclo while (true) para repetir mientras la entrada no sea un numero entero valido
    static int s(String mensaje) {
        while (true) {
            System.out.print(mensaje); // Muestra el mensaje indicando que dato se espera
            if (sc.hasNextInt()) { // Verifica si lo que el usuario escribio es un numero entero
                return sc.nextInt(); // Si es entero, lo lee y lo regresa (termina el ciclo)
            } else {
                System.out.println("¡Ojo! Ingresa solo un numero entero."); // Avisa que no es entero
                sc.next(); // Descarta la palabra/letra invalida para que no se quede en bucle infinito
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== CONFIGURACION INICIAL DEL GRAFO ===");

        // Pide el numero de nodos; el ciclo while evita que pongan 0 o numeros negativos
        int n = s("Numero de nodos (ej. 4): ");
        while (n <= 0) {
            System.out.println("El numero de nodos debe ser mayor a 0.");
            n = s("Numero de nodos (ej. 4): ");
        }

        // Pide el tipo (1 = digrafo, 2 = grafo no dirigido); el while fuerza a elegir solo 1 o 2
        int tipoOpc = s("Tipo (1 = Digrafo, 2 = Grafo no dirigido): ");
        while (tipoOpc != 1 && tipoOpc != 2) {
            System.out.println("Elige solo 1 o 2.");
            tipoOpc = s("Tipo (1 = Digrafo, 2 = Grafo no dirigido): ");
        }
        // Convierte la eleccion en booleano: true si es digrafo (1), false si es no dirigido (2)
        boolean esDigrafo = (tipoOpc == 1);

        // Crea el objeto grafo llamando al constructor de Grafo con n nodos y el tipo elegido
        Grafo grafo = new Grafo(n, esDigrafo);
        int opcion;

        // Ciclo do-while: muestra el menu al menos una vez y lo repite hasta que elijan 9 (Salir)
        do {
            System.out.println("\n=== Grafo/Digrafo ===");
            System.out.println("1. Insertar arista");
            System.out.println("2. Insertar conjunto aristas");
            System.out.println("3. Borrar arista");
            System.out.println("4. Obtener peso entre dos nodos.");
            System.out.println("5. Obtener grado de un nodo.");
            System.out.println("6. Imprimir matriz de adyacencia.");
            System.out.println("7. Dijkstra");
            System.out.println("8. Kruskal/Prim");
            System.out.println("9. Salir");

            opcion = s("Elige opcion (1-9): "); // Lee la opcion de forma segura

            // Estructura switch: compara "opcion" y ejecuta solo el caso correspondiente
            switch (opcion) {
                case 1:
                    // Pide origen, destino y peso en orden y llama a insertarArista
                    grafo.insertarArista(
                        s("Nodo origen (ej. 1): "),
                        s("Nodo destino (ej. 2): "),
                        s("Peso (ej. 5, o 1 si no es ponderado): ")
                    );
                    break;

                case 2:
                    // Llama a insertarConjuntoAristas para agregar varias aristas seguidas
                    grafo.insertarConjuntoAristas(sc);
                    break;

                case 3:
                    // Pide origen y destino y llama a borrarArista para quitar la conexion
                    grafo.borrarArista(
                        s("Nodo origen a desconectar (ej. 1): "),
                        s("Nodo destino a desconectar (ej. 2): ")
                    );
                    break;

                case 4:
                    // Pide dos nodos y llama a obtenerPeso para consultar su conexion
                    grafo.obtenerPeso(
                        s("Nodo origen (ej. 1): "),
                        s("Nodo destino (ej. 2): ")
                    );
                    break;

                case 5:
                    // Pide un nodo y llama a obtenerGradoNodo para calcular su grado
                    grafo.obtenerGradoNodo(s("Ingresa el nodo (ej. 1): "));
                    break;

                case 6:
                    // Imprime en pantalla toda la matriz de adyacencia
                    grafo.imprimirMatrizAdyacencias();
                    break;

                case 7:
                    // Pide nodo de salida y llegada para calcular la ruta mas corta con Dijkstra
                    grafo.Dijkstra(
                        s("Nodo de salida / origen (ej. 1): "),
                        s("Nodo de llegada / destino (ej. 4): ")
                    );
                    break;

                case 8:
                    // Ejecuta Prim para obtener el Arbol de Expansion Minima
                    grafo.Prim();
                    break;

                case 9:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    // Se ejecuta si escriben un numero distinto de 1..9
                    System.out.println("Opcion invalida, elige un numero del 1 al 9.");
            }
        } while (opcion != 9);

        sc.close(); // Cierra el Scanner al salir del programa
    }
}