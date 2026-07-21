package actividad2gestionproductos;

/**
 * Clase derivada que representa un producto electrónico.
 */
public class ProductoElectronico extends Producto {

    private String marca;
    private int garantiaMeses;

    public ProductoElectronico(String codigo, String nombre, double precio,
            int cantidad, String marca, int garantiaMeses) {

        super(codigo, nombre, precio, cantidad);

        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Marca: " + marca);
        System.out.println("Garantía: " + garantiaMeses + " meses");
    }

    public void mostrarGarantia() {
        System.out.println("Este producto cuenta con " + garantiaMeses + " meses de garantía.");
    }
}

