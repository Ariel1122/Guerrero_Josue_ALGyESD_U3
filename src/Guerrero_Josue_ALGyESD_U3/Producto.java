package Guerrero_Josue_ALGyESD_U3;

public class Producto { // Clase que representa un producto del inventario

    private String nombre; // Guarda el nombre del producto
    private int beneficio; // Guarda el beneficio o ganancia del producto
    private int peso; // Guarda el peso o espacio que ocupa el producto
    private int costo; // Guarda el costo del producto

    public Producto(String nombre, int beneficio, int peso, int costo) { // Constructor para crear un producto
        this.nombre = nombre; // Asigna el nombre recibido al atributo nombre
        this.beneficio = beneficio; // Asigna el beneficio recibido al atributo beneficio
        this.peso = peso; // Asigna el peso recibido al atributo peso
        this.costo = costo; // Asigna el costo recibido al atributo costo
    }

    public String getNombre() { // Método get para obtener el nombre del producto
        return nombre; // Devuelve el nombre del producto
    }

    public int getBeneficio() { // Método get para obtener el beneficio del producto
        return beneficio; // Devuelve el beneficio del producto
    }

    public int getPeso() { // Método get para obtener el peso del producto
        return peso; // Devuelve el peso del producto
    }

    public int getCosto() { //metodo get para obtener el costo del producto
        return costo; // Devuelve el costo del producto
    }
}