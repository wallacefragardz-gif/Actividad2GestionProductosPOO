package actividad2gestionproductos;

// Clase Inventario
// Contiene operaciones relacionadas con los productos registrados.
public class Inventario {

    // Método para mostrar el resumen de inventario de un producto
    public void mostrarResumen(Producto producto) {
        producto.mostrarDatos();
        System.out.println("Valor total en inventario: $" + producto.calcularValorInventario());
        System.out.println("Estado: " + producto.verificarExistencia());
    }
}
