package actividad2gestionproductos;

// Clase principal del programa
public class Actividad2GestionProductos {

    public static void main(String[] args) {

        // Instanciación de objetos de la clase Producto
        Producto producto1 = new Producto("P001", "Laptop Lenovo", 18500.00, 8);
        Producto producto2 = new Producto("P002", "Mouse inalámbrico", 450.00, 20);
        Producto producto3 = new Producto("P003", "Teclado mecánico", 1200.00, 6);

        // Objeto de la clase Inventario
        Inventario inventario = new Inventario();

        System.out.println("==============================================");
        System.out.println("       SISTEMA DE GESTIÓN DE PRODUCTOS");
        System.out.println("==============================================");

        System.out.println("\n------------- PRODUCTO 1 -------------");
        inventario.mostrarResumen(producto1);

        System.out.println("\n------------- PRODUCTO 2 -------------");
        inventario.mostrarResumen(producto2);

        System.out.println("\n------------- PRODUCTO 3 -------------");
        inventario.mostrarResumen(producto3);

        System.out.println("\n==============================================");
        System.out.println("Programa finalizado correctamente.");
        System.out.println("==============================================");
    }
}
