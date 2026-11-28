package inventario;

// Interfaz para administrar el stock de los productos.
public interface Gestionable {

    void agregarStock(int cantidad);

    void retirarStock(int cantidad);
}
