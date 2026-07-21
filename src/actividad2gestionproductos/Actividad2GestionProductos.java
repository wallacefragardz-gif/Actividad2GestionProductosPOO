package actividad2gestionproductos;

public class Actividad2GestionProductos {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("     SISTEMA DE GESTIÓN DE PRODUCTOS");
        System.out.println("====================================");

        ProductoElectronico producto1 = new ProductoElectronico(
                "P001",
                "Laptop",
                18500.00,
                4,
                "Lenovo",
                24
        );

        ProductoAlimenticio producto2 = new ProductoAlimenticio(
                "P002",
                "Yogur natural",
                28.50,
                15,
                "30/07/2026",
                true
        );

        System.out.println("\n--------- PRODUCTO ELECTRÓNICO ---------");
        producto1.mostrarDatos();
        System.out.println("Valor total en inventario: $"
                + producto1.calcularValorInventario());
        System.out.println("Estado: " + producto1.verificarExistencia());
        producto1.mostrarGarantia();

        System.out.println("\n--------- PRODUCTO ALIMENTICIO ---------");
        producto2.mostrarDatos();
        System.out.println("Valor total en inventario: $"
                + producto2.calcularValorInventario());
        System.out.println("Estado: " + producto2.verificarExistencia());
        producto2.verificarConservacion();

        System.out.println("\n====================================");
        System.out.println("Programa finalizado correctamente.");
        System.out.println("====================================");
    }
}
