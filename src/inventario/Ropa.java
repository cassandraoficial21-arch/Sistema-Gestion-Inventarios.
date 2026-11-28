package inventario;

// Subclase que representa prendas de vestir.
public class Ropa extends Producto {

    private String talla;
    private String material;

    public Ropa(String codigo, String nombre,
                double precio, int cantidad,
                String talla, String material) {

        super(codigo, nombre, precio, cantidad);

        this.talla = talla;
        this.material = material;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("TIPO: ROPA");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Talla: " + talla);
        System.out.println("Material: " + material);
        System.out.println("Precio: $" + precio);
        System.out.println("Existencias: " + cantidad);
        System.out.println("Valor total: $" + calcularValorInventario());
        System.out.println("--------------------------------");
    }
}
