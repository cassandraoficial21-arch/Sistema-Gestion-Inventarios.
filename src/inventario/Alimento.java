package inventario;

// Subclase que representa productos alimenticios.
public class Alimento extends Producto {

    private String fechaCaducidad;
    private boolean perecedero;

    public Alimento(String codigo, String nombre,
                    double precio, int cantidad,
                    String fechaCaducidad, boolean perecedero) {

        super(codigo, nombre, precio, cantidad);

        this.fechaCaducidad = fechaCaducidad;
        this.perecedero = perecedero;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("TIPO: ALIMENTO");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Perecedero: " + (perecedero ? "Sí" : "No"));
        System.out.println("Precio: $" + precio);
        System.out.println("Existencias: " + cantidad);
        System.out.println("Valor total: $" + calcularValorInventario());
        System.out.println("--------------------------------");
    }
}
