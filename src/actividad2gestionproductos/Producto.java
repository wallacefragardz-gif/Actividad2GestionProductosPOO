package actividad2gestionproductos;

/**
 * Clase base que representa la información general de un producto.
 * Sus atributos y métodos serán reutilizados por las clases derivadas.
 */
public class Producto {

    // Atributos generales de todos los productos
    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidad;

    /**
     * Constructor de la clase base Producto.
     */
    public Producto(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    /**
     * Muestra los datos generales del producto.
     */
    public void mostrarDatos() {
        System.out.println("Código: " + codigo);
        System.out.println("Producto: " + nombre);
        System.out.println("Precio unitario: $" + precio);
        System.out.println("Cantidad disponible: " + cantidad);
    }

    /**
     * Calcula el valor total del producto en el inventario.
     */
    public double calcularValorInventario() {
        return precio * cantidad;
    }

    /**
     * Revisa si existen unidades disponibles.
     */
    public String verificarExistencia() {
        if (cantidad > 0) {
            return "Disponible";
        } else {
            return "Agotado";
        }
    }
}