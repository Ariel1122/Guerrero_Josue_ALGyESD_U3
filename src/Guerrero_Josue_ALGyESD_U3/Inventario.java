package Guerrero_Josue_ALGyESD_U3;

import java.util.ArrayList; // Permite usar listas dinámicas para guardar productos seleccionadosv
import java.util.Collections; // Permite invertir el orden de una lista
import java.util.List; // Permite trabajar con listas
import java.util.Arrays; // Permite llenar arreglos con un mismo valor

public class Inventario { // Clase donde estarán los métodos para resolver el problema

    private static int llamadasRecursivas = 0; // Cuenta cuántas llamadas hace el método recursivo

    public static void reiniciarContador() { // Método para reiniciar el contador antes de una prueba
        llamadasRecursivas = 0; // Coloca el contador en cero
    }

    public static int getLlamadasRecursivas() { // Método para obtener el número de llamadas recursivas
        return llamadasRecursivas; // Devuelve la cantidad de llamadas realizadas
    }

    public static int resolverRecursivo(Producto[] productos, int indice, int capacidad, int presupuesto) { // Método recursivo simple
        llamadasRecursivas++; // Aumenta el contador cada vez que se llama al método.

        if (indice == productos.length || capacidad == 0 || presupuesto == 0) { // Caso base: no hay más productos o recursos.
            return 0; // Devuelve 0 porque ya no se puede obtener más beneficio
        }

        Producto actual = productos[indice]; // Obtiene el producto que se está analizando

        if (actual.getPeso() > capacidad || actual.getCosto() > presupuesto) { // Verifica si el producto no cabe o cuesta demasiado
            return resolverRecursivo(productos, indice + 1, capacidad, presupuesto); // Pasa al siguiente producto sin incluir el actual
        }

        int noIncluir = resolverRecursivo(productos, indice + 1, capacidad, presupuesto); // Calcula el beneficio si no se incluye el producto

        int incluir = actual.getBeneficio() + resolverRecursivo( // Calcula el beneficio si se incluye el producto
                productos, // Envía la lista de productos
                indice + 1, // Pasa al siguiente producto
                capacidad - actual.getPeso(), // Resta el peso del producto incluido
                presupuesto - actual.getCosto() // Resta el costo del producto incluido
        );

        return Math.max(incluir, noIncluir); // Devuelve la mejor opción entre incluir o no incluir
    }

    public static int resolverTopDown(Producto[] productos, int capacidad, int presupuesto) { // Método inicial para top-down
        int[][][] memo = new int[productos.length][capacidad + 1][presupuesto + 1]; // Crea una matriz para guardar resultados

        for (int i = 0; i < memo.length; i++) { // Recorre los productos dentro de la matriz
            for (int c = 0; c <= capacidad; c++) { // Recorre todas las capacidades posibles
                Arrays.fill(memo[i][c], -1); // Llena cada posición con -1 para indicar que no ha sido calculada
            }
        }

        return resolverTopDownRec(productos, 0, capacidad, presupuesto, memo); // Llama al método recursivo con memoria
    }

    private static int resolverTopDownRec(Producto[] productos, int indice, int capacidad, int presupuesto, int[][][] memo) { // Método top-down real.
        if (indice == productos.length || capacidad == 0 || presupuesto == 0) { // Caso base
            return 0; // Devuelve 0 porque no se puede agregar más beneficio
        }

        if (memo[indice][capacidad][presupuesto] != -1) { // Verifica si el resultado ya fue calculado
            return memo[indice][capacidad][presupuesto]; // Devuelve el resultado guardado
        }

        Producto actual = productos[indice]; // Obtiene el producto actual

        int resultado; // Variable para guardar la mejor respuesta

        if (actual.getPeso() > capacidad || actual.getCosto() > presupuesto) { // Verifica si el producto no puede incluirse
            resultado = resolverTopDownRec(productos, indice + 1, capacidad, presupuesto, memo); // Calcula sin incluirlo
        } else { // Si el producto sí puede incluirse.
            int noIncluir = resolverTopDownRec(productos, indice + 1, capacidad, presupuesto, memo); // Opción de no incluir

            int incluir = actual.getBeneficio() + resolverTopDownRec( // Opción de incluir
                    productos, // Lista de productos
                    indice + 1, // Siguiente producto
                    capacidad - actual.getPeso(), // Capacidad restante
                    presupuesto - actual.getCosto(), // Presupuesto restante
                    memo // Matriz de memoria
            );

            resultado = Math.max(incluir, noIncluir); // Guarda la mejor opción
        }

        memo[indice][capacidad][presupuesto] = resultado; // Guarda el resultado para no repetir cálculos
        return resultado; // Devuelve el mejor resultado encontrado
    }

    public static int[][][] resolverBottomUp(Producto[] productos, int capacidadMaxima, int presupuestoMaximo) { // Método bottom-upv
        int n = productos.length; // Guarda la cantidad de productos.

        int[][][] dp = new int[n + 1][capacidadMaxima + 1][presupuestoMaximo + 1]; // Crea la tabla dinámica

        for (int i = 1; i <= n; i++) { // Recorre los productos
            Producto actual = productos[i - 1]; // Obtiene el producto actual

            for (int capacidad = 0; capacidad <= capacidadMaxima; capacidad++) { // Recorre cada capacidad posible
                for (int presupuesto = 0; presupuesto <= presupuestoMaximo; presupuesto++) { // Recorre cada presupuesto posible

                    dp[i][capacidad][presupuesto] = dp[i - 1][capacidad][presupuesto]; // Primero asume que no se incluye el producto

                    if (actual.getPeso() <= capacidad && actual.getCosto() <= presupuesto) { // Verifica si el producto puede incluirse
                        int incluir = actual.getBeneficio() + dp[i - 1][capacidad - actual.getPeso()][presupuesto - actual.getCosto()]; // Calcula beneficio incluyendo el producto.

                        dp[i][capacidad][presupuesto] = Math.max( // Guarda el mejor valor
                                dp[i][capacidad][presupuesto], // Valor sin incluir el producto
                                incluir // Valor incluyendo el producto
                        );
                    }
                }
            }
        }

        return dp; // Devuelve la tabla completa con los resultados
    }

    public static List<Producto> obtenerProductosSeleccionados(Producto[] productos, int[][][] dp, int capacidad, int presupuesto) { // metodo para saber qué productos se eligieron
        List<Producto> seleccionados = new ArrayList<>(); // Crea una lista para guardar los productos seleccionados

        int i = productos.length; // Empieza desde el último producto

        while (i > 0) { // Recorre la tabla hacia atrás.
            if (dp[i][capacidad][presupuesto] != dp[i - 1][capacidad][presupuesto]) { // Si el valor cambió, significa que el producto fue incluido
                Producto producto = productos[i - 1]; // Obtiene el producto seleccionado

                seleccionados.add(producto); // Agrega el producto a la lista

                capacidad = capacidad - producto.getPeso(); // Resta el peso del producto
                presupuesto = presupuesto - producto.getCosto(); // Resta el costo del producto
            }

            i--; // Pasa al producto anterior
        }

        Collections.reverse(seleccionados); // Invierte la lista para mostrar los productos en orden correcto

        return seleccionados; // Devuelve la lista de productos seleccionados
    }
}