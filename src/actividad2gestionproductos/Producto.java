package actividad2gestionproductos;

// Clase Producto
// Representa un producto dentro del inventario.
public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    private int cantidad;

    // Constructor de la clase Producto
    public Producto(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Método para mostrar los datos principales del producto
    public void mostrarDatos() {
        System.out.println("Código: " + codigo);
        System.out.println("Producto: " + nombre);
        System.out.println("Precio unitario: $" + precio);
        System.out.println("Cantidad disponible: " + cantidad);
    }

    // Método para calcular el valor total del producto en inventario
    public double calcularValorInventario() {
        return precio * cantidad;
    }

    // Método para revisar si hay existencias disponibles
    public String verificarExistencia() {
        if (cantidad > 0) {
            return "Disponible";
        } else {
            return "Agotado";
        }
    }
}
