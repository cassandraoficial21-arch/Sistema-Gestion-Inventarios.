package inventario;

// Clase para realizar pruebas del sistema de inventario.
public class PruebasInventario {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" PRUEBAS DEL SISTEMA");
        System.out.println("================================");

        Inventario inventario = new Inventario();

        // Crear productos para las pruebas.
        Electronico laptop = new Electronico(
            "E100", "Laptop", 100.00, 2,
            "Lenovo", 12
        );

        Alimento alimento = new Alimento(
            "A100", "Arroz", 5.00, 3,
            "2027-12-31", false
        );

        Ropa ropa = new Ropa(
            "R100", "Playera", 10.00, 4,
            "Grande", "Algodón"
        );

        // PRUEBA 1: registrar productos.
        inventario.registrarProducto(laptop);
        inventario.registrarProducto(alimento);
        inventario.registrarProducto(ropa);

        verificar(
            inventario.obtenerTotalProductos() == 3,
            "Registro de productos"
        );

        // PRUEBA 2: buscar un producto.
        verificar(
            inventario.buscarProducto("E100") != null,
            "Búsqueda de producto existente"
        );

        // PRUEBA 3: buscar un producto inexistente.
        verificar(
            inventario.buscarProducto("X999") == null,
            "Búsqueda de producto inexistente"
        );

        // PRUEBA 4: calcular el valor total.
        // 100*2 + 5*3 + 10*4 = 255.
        verificar(
            Math.abs(inventario.calcularValorTotal() - 255.00) < 0.001,
            "Cálculo del valor total"
        );

        // PRUEBA 5: agregar existencias.
        laptop.agregarStock(3);

        verificar(
            laptop.getCantidad() == 5,
            "Agregar existencias"
        );

        // PRUEBA 6: retirar existencias.
        laptop.retirarStock(2);

        verificar(
            laptop.getCantidad() == 3,
            "Retirar existencias"
        );

        // PRUEBA 7: impedir retirar más existencias de las disponibles.
        boolean retiroInvalido = false;

        try {
            laptop.retirarStock(100);
        } catch (IllegalArgumentException e) {
            retiroInvalido = true;
        }

        verificar(
            retiroInvalido,
            "Validación de retiro excesivo"
        );

        // PRUEBA 8: impedir registrar códigos duplicados.
        boolean duplicadoDetectado = false;

        try {
            inventario.registrarProducto(
                new Electronico(
                    "E100", "Otra laptop", 200.00, 1,
                    "HP", 24
                )
            );
        } catch (IllegalArgumentException e) {
            duplicadoDetectado = true;
        }

        verificar(
            duplicadoDetectado,
            "Validación de códigos duplicados"
        );

        System.out.println("\nPruebas finalizadas.");
    }

    // Método auxiliar para mostrar el resultado de cada prueba.
    private static void verificar(boolean condicion, String descripcion) {

        if (condicion) {
            System.out.println("[CORRECTO] " + descripcion);
        } else {
            System.out.println("[ERROR] " + descripcion);
        }
    }
}
