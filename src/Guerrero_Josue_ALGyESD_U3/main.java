package Guerrero_Josue_ALGyESD_U3;

import java.util.List; //Permite trabajar con listas
import java.util.Scanner; //Permite leer datos ingresados por teclado

public class main { // Clase principal del programa

    private static Scanner scanner = new Scanner(System.in); //Crea un Scanner para leer datos del usuario

    public static void main(String[] args) { //Mrtodo principal obligatorio donde inicia el programa
        boolean salir = false; //Variable para controlar el menu

        while (!salir) { //pite el menu mientras salir sea falso
            mostrarMenu(); //Llama al método que muestra el menu

            int opcion = leerEntero("Seleccione una opcion: "); //Lee la opcion del usuario

            switch (opcion) { //Evalua la opcion ingresada
                case 1: //Opcipn para ejecutar el caso 1
                    casoPrueba1(); //Llama al caso de prueba 1
                    break; //Termina esta opción

                case 2: // Opción para ejecutar el caso 2
                    casoPrueba2(); // Llama al caso de prueba 2
                    break; // Termina esta opción

                case 3: // Opción para ejecutar el caso 3
                    casoPrueba3(); // Llama al caso de prueba 
                    break; // Termina esta opción

                case 4: // Opción para ingresar datos manuales
                    casoManual(); // Llama al método para ingresar productos
                    break; // Termina esta opción

                case 0: // Opción para salir
                    salir = true; // Cambia la variable para cerrar el menú
                    System.out.println("Programa finalizado."); // Muestra mensaje final
                    break; // Termina esta opción

                default: // Si la opción no existe
                    System.out.println("Opcion no valida."); // Muestra mensaje de error
                    break; // Termina el caso default
            }
        }

        scanner.close(); // Cierra el Scanner al finalizar el programa
    }

    public static void mostrarMenu() { // Método que muestra el menú principalv
        System.out.println("\n======================================"); // Línea decorativa
        System.out.println(" SISTEMA DE OPTIMIZACION DE INVENTARIO"); // Título del programa
        System.out.println("======================================"); // Línea decorativa
        System.out.println("1. Ejecutar caso de prueba 1"); // Primera opción.
        System.out.println("2. Ejecutar caso de prueba 2"); // Segunda opció
        System.out.println("3. Ejecutar caso de prueba 3"); // Tercera opción
        System.out.println("4. Ingresar productos manualmente"); // Cuarta opción
        System.out.println("0. Salir"); // Opción para salir
    }

    public static int leerEntero(String mensaje) { // Método para leer números enteros con validaciónvv
        while (true) { // Repite hasta que el usuario escriba un número correcto
            try { // Intenta leer el número
                System.out.print(mensaje); // Muestra el mensaje al usuario
                return Integer.parseInt(scanner.nextLine()); // Convierte el texto ingresado a entero
            } catch (NumberFormatException e) { // Captura el error si el usuario no escribe un número
                System.out.println("Debe ingresar un numero entero."); // Muestra mensaje de error
            }
        }
    }

    public static void casoPrueba1() { // Método para el primer caso de prueba
        Producto[] productos = { // Crea el arreglo de productos
                new Producto("Producto A", 60, 10, 20), // Producto A
                new Producto("Producto B", 100, 20, 30), // Producto B
                new Producto("Producto C", 120, 30, 40) // Producto C
        };

        ejecutarPrueba("Caso de prueba 1", productos, 50, 70); // Ejecuta la prueba con capacidad y presupuestov
    }

    public static void casoPrueba2() { // Método para el segundo caso de prueba
        Producto[] productos = { // Crea el arreglo de productos
                new Producto("Producto A", 15, 2, 3), // Producto A
                new Producto("Producto B", 25, 3, 4), // Producto B
                new Producto("Producto C", 35, 4, 5), // Producto C
                new Producto("Producto D", 45, 5, 8) // Producto D
        };

        ejecutarPrueba("Caso de prueba 2", productos, 7, 9); // Ejecuta la prueba con capacidad 7 y presupuesto 9
    }

    public static void casoPrueba3() { // Método para el tercer caso de prueba
        Producto[] productos = { // Crea el arreglo de productos
                new Producto("Mouse", 20, 1, 5), // Producto Mouse
                new Producto("Teclado", 30, 2, 8), // Producto Teclado
                new Producto("Monitor", 90, 5, 25), // Producto Monitor
                new Producto("Impresora", 65, 4, 20) // Producto Impresora
        };

        ejecutarPrueba("Caso de prueba 3", productos, 10, 45); // Ejecuta la prueba con capacidad y presupuesto
    }

    public static void casoManual() { // Método para ingresar productos manualmente
        int cantidad = leerEntero("Ingrese la cantidad de productos: "); // Lee la cantidad de productos

        Producto[] productos = new Producto[cantidad]; // Crea el arreglo con la cantidad ingresada

        for (int i = 0; i < cantidad; i++) { // Recorre cada producto
            System.out.println("\nProducto " + (i + 1)); // Muestra el número del producto

            System.out.print("Nombre: "); // Pide el nombre
            String nombre = scanner.nextLine(); // Lee el nombre

            int beneficio = leerEntero("Beneficio: "); // Lee el beneficio
            int peso = leerEntero("Peso o espacio: "); // Lee el peso o espacio
            int costo = leerEntero("Costo: "); // Lee el costo

            productos[i] = new Producto(nombre, beneficio, peso, costo); // Crea y guarda el producto
        }

        int capacidad = leerEntero("\nIngrese la capacidad maxima: "); // Lee la capacidad máxima
        int presupuesto = leerEntero("Ingrese el presupuesto disponible: "); // Lee el presupuesto disponible

        ejecutarPrueba("Caso ingresado por el usuario", productos, capacidad, presupuesto); // Ejecuta la prueba manual
    }

    public static void ejecutarPrueba(String nombreCaso, Producto[] productos, int capacidad, int presupuesto) { // Método que ejecuta los tres enfoques.
        System.out.println("\n======================================"); // Línea decorativa
        System.out.println(nombreCaso); // Muestra el nombre del caso
        System.out.println("======================================"); // Línea decorativa

        System.out.println("Capacidad maxima: " + capacidad); // Muestra la capacidad máxima
        System.out.println("Presupuesto disponible: " + presupuesto); // Muestra el presupuesto

        System.out.println("\nProductos disponibles:"); // Título de productos

        for (Producto p : productos) { // Recorre los productos
            System.out.println("- " + p.getNombre()
                    + " | Beneficio: " + p.getBeneficio()
                    + " | Espacio: " + p.getPeso()
                    + " | Costo: " + p.getCosto()); // Muestra los datos del producto
        }

        Inventario.reiniciarContador(); // Reinicia el contador del método recursivo

        long inicioRecursivo = System.nanoTime(); // Guarda el tiempo antes del recursivo
        int resultadoRecursivo = Inventario.resolverRecursivo(productos, 0, capacidad, presupuesto); // Ejecuta el método recursivo
        long finRecursivo = System.nanoTime(); // Guarda el tiempo después del recursivo

        long inicioTopDown = System.nanoTime(); // Guarda el tiempo antes del top-down
        int resultadoTopDown = Inventario.resolverTopDown(productos, capacidad, presupuesto); // Ejecuta el método top-down
        long finTopDown = System.nanoTime(); // Guarda el tiempo después del top-down

        long inicioBottomUp = System.nanoTime(); // Guarda el tiempo antes del bottom-up
        int[][][] tabla = Inventario.resolverBottomUp(productos, capacidad, presupuesto); // Ejecuta el método bottom-up
        int resultadoBottomUp = tabla[productos.length][capacidad][presupuesto]; // Obtiene el resultado final de la tabla
        long finBottomUp = System.nanoTime(); // Guarda el tiempo después del bottom-up

        List<Producto> seleccionados = Inventario.obtenerProductosSeleccionados(productos, tabla, capacidad, presupuesto); // Obtiene productos seleccionados

        System.out.println("\nRESULTADOS"); // Título de resultadosv

        System.out.println("\nEnfoque recursivo"); // Título del enfoque recursivo
        System.out.println("Beneficio maximo: " + resultadoRecursivo); // Muestra beneficio máximo
        System.out.println("Tiempo: " + ((finRecursivo - inicioRecursivo) / 1_000_000.0) + " ms"); // Muestra tiempo en milisegundos
        System.out.println("Llamadas recursivas: " + Inventario.getLlamadasRecursivas()); // Muestra llamadas recursiva

        System.out.println("\nEnfoque top-down"); // Título del enfoque top-down
        System.out.println("Beneficio maximo: " + resultadoTopDown); // Muestra beneficio máximo
        System.out.println("Tiempo: " + ((finTopDown - inicioTopDown) / 1_000_000.0) + " ms"); // Muestra tiempo

        System.out.println("\nEnfoque bottom-up"); // Título del enfoque bottom-up
        System.out.println("Beneficio maximo: " + resultadoBottomUp); // Muestra beneficio máximo
        System.out.println("Tiempo: " + ((finBottomUp - inicioBottomUp) / 1_000_000.0) + " ms"); // Muestra tiempo

        System.out.println("\nPRODUCTOS SELECCIONADOS"); // Título de productos seleccionados

        int pesoTotal = 0; // Variable para sumar el peso total
        int costoTotal = 0; // Variable para sumar el costo total

        for (Producto p : seleccionados) { // Recorre los productos seleccionados
            System.out.println("- " + p.getNombre()); // Muestra el nombre del producto
            pesoTotal = pesoTotal + p.getPeso(); // Suma el peso
            costoTotal = costoTotal + p.getCosto(); // Suma el costo
        }

        System.out.println("\nEspacio utilizado: " + pesoTotal); // Muestra el espacio usado
        System.out.println("Presupuesto utilizado: " + costoTotal); // Muestra el presupuesto usado
        System.out.println("Beneficio total: " + resultadoBottomUp); // Muestra el beneficio fina

        System.out.println("\nCOMPLEJIDAD"); // Título de complejidad
        System.out.println("Recursivo: tiempo O(2^n), espacio O(n)"); // Complejidad recursiva
        System.out.println("Top-down: tiempo O(n*C*P), espacio O(n*C*P)"); // Complejidad top-down
        System.out.println("Bottom-up: tiempo O(n*C*P), espacio O(n*C*P)"); // Complejidad bottom-up
    }
}
