package actividad2gestionproductos;

/**
 * Clase derivada que representa un producto alimenticio.
 */
public class ProductoAlimenticio extends Producto {

    private String fechaCaducidad;
    private boolean requiereRefrigeracion;

    public ProductoAlimenticio(String codigo, String nombre, double precio,
            int cantidad, String fechaCaducidad, boolean requiereRefrigeracion) {

        super(codigo, nombre, precio, cantidad);

        this.fechaCaducidad = fechaCaducidad;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Requiere refrigeración: "
                + (requiereRefrigeracion ? "Sí" : "No"));
    }

    public void verificarConservacion() {
        if (requiereRefrigeracion) {
            System.out.println("Este producto debe mantenerse refrigerado.");
        } else {
            System.out.println("Este producto no requiere refrigeración.");
        }
    }
}

