package inventario;

import java.util.ArrayList;
import java.util.List;

// Clase encargada de administrar el inventario.
public class Inventario {

    private List<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    // Sobrecarga 1: registra un producto.
    public void registrarProducto(Producto producto) {

        if (buscarProducto(producto.getCodigo()) != null) {
            throw new IllegalArgumentException(
                "Ya existe un producto con ese código."
            );
        }

        productos.add(producto);
        System.out.println("Producto registrado correctamente.");
    }

    // Sobrecarga 2: registra un producto y agrega stock adicional.
    public void registrarProducto(Producto producto, int stockAdicional) {

        if (buscarProducto(producto.getCodigo()) != null) {
            throw new IllegalArgumentException(
                "Ya existe un producto con ese código."
            );
        }

        if (stockAdicional < 0) {
            throw new IllegalArgumentException(
                "El stock adicional no puede ser negativo."
            );
        }

        producto.agregarStock(stockAdicional);
        productos.add(producto);

        System.out.println("Producto registrado con stock adicional.");
    }

    // Busca un producto utilizando su código.
    public Producto buscarProducto(String codigo) {

        for (Producto producto : productos) {
            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return producto;
            }
        }

        return null;
    }

    // Muestra todos los productos.
    public void mostrarInventario() {

        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }

        for (Producto producto : productos) {
            producto.mostrarInformacion();
        }
    }

    // Calcula el valor económico de todo el inventario.
    public double calcularValorTotal() {

        double total = 0;

        for (Producto producto : productos) {
            total += producto.calcularValorInventario();
        }

        return total;
    }

    public int obtenerTotalProductos() {
        return productos.size();
    }
}
