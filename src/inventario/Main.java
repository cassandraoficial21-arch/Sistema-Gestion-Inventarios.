package inventario;

// Clase principal del sistema.
public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" SISTEMA DE GESTIÓN DE INVENTARIOS");
        System.out.println("======================================");

        Inventario inventario = new Inventario();

        // Creación de objetos de diferentes subclases.
        Electronico laptop = new Electronico(
            "E001", "Laptop", 12500.00, 5,
            "HP", 24
        );

        Alimento leche = new Alimento(
            "A001", "Leche", 28.50, 30,
            "2027-03-15", true
        );

        Ropa camisa = new Ropa(
            "R001", "Camisa", 350.00, 15,
            "M", "Algodón"
        );

        // Registro de productos.
        inventario.registrarProducto(laptop);
        inventario.registrarProducto(leche, 10);
        inventario.registrarProducto(camisa);

        // Demostración de polimorfismo dinámico:
        // una referencia Producto puede representar diferentes subclases.
        System.out.println("\n--- INFORMACIÓN DE PRODUCTOS ---");

        Producto[] productos = {laptop, leche, camisa};

        for (Producto producto : productos) {
            producto.mostrarInformacion();
        }

        // Uso de la interfaz Gestionable.
        System.out.println("\n--- ADMINISTRACIÓN DE EXISTENCIAS ---");

        Gestionable gestionLaptop = laptop;
        gestionLaptop.agregarStock(2);

        System.out.println("Se agregaron 2 laptops.");

        gestionLaptop.retirarStock(1);

        System.out.println("Se retiró 1 laptop.");

        // Búsqueda de producto.
        System.out.println("\n--- BÚSQUEDA DE PRODUCTO ---");

        Producto encontrado = inventario.buscarProducto("A001");

        if (encontrado != null) {
            System.out.println("Producto encontrado: "
                + encontrado.getNombre());
        } else {
            System.out.println("Producto no encontrado.");
        }

        // Ejemplo de downcasting seguro.
        System.out.println("\n--- INFORMACIÓN ESPECIALIZADA ---");

        Producto productoBuscado = inventario.buscarProducto("E001");

        if (productoBuscado instanceof Electronico) {
            Electronico electronico = (Electronico) productoBuscado;

            System.out.println("Se encontró un producto electrónico.");
            System.out.println("Marca: " + electronico.getMarca());
        }

        // Resumen del inventario.
        System.out.println("\n--- RESUMEN GENERAL ---");

        inventario.mostrarInventario();

        System.out.println("Cantidad de tipos de productos registrados: "
            + inventario.obtenerTotalProductos());

        System.out.printf(
            "Valor total del inventario: $%.2f%n",
            inventario.calcularValorTotal()
        );

        System.out.println("\nSistema finalizado correctamente.");
    }
}
