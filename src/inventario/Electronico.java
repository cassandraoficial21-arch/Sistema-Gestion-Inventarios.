package inventario;

// Subclase que representa productos electrónicos.
public class Electronico extends Producto {

    private String marca;
    private int garantiaMeses;

    public Electronico(String codigo, String nombre,
                       double precio, int cantidad,
                       String marca, int garantiaMeses) {

        super(codigo, nombre, precio, cantidad);

        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("TIPO: ELECTRÓNICO");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Marca: " + marca);
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Precio: $" + precio);
        System.out.println("Existencias: " + cantidad);
        System.out.println("Valor total: $" + calcularValorInventario());
        System.out.println("--------------------------------");
    }
}
