package inventario;

// Clase abstracta que representa un producto general.
public abstract class Producto implements Gestionable {

    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidad;

    public Producto(String codigo, String nombre,
                    double precio, int cantidad) {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        if (precio < 0 || cantidad < 0) {
            throw new IllegalArgumentException(
                "El precio y la cantidad no pueden ser negativos."
            );
        }

        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Método abstracto que implementará cada subclase.
    public abstract void mostrarInformacion();

    // Calcula el valor total de las existencias.
    public double calcularValorInventario() {
        return precio * cantidad;
    }

    @Override
    public void agregarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero."
            );
        }

        this.cantidad += cantidad;
    }

    @Override
    public void retirarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero."
            );
        }

        if (cantidad > this.cantidad) {
            throw new IllegalArgumentException(
                "No hay suficiente existencia."
            );
        }

        this.cantidad -= cantidad;
    }
}
