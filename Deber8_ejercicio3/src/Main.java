public class Main {
    public static void main(String[] args) {

        // prueba de excepciones
        try {
            new ProductoElectronico("", "Laptop", -1000, 5, "Dell", 12);
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        Inventario inv = new Inventario("Tienda POO");

        inv.agregarProducto(new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Laptop", 800, 10, "Dell", 12));
        inv.agregarProducto(new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Monitor", 200, 5, "Samsung", 24));
        inv.agregarProducto(new ProductoAlimenticio(Inventario.generarCodigo("FOOD"), "Leche", 1.20, 50, "01-01-2026", true));
        inv.agregarProducto(new ProductoAlimenticio(Inventario.generarCodigo("FOOD"), "Pan", 0.50, 100, "05-12-2025", false));
        inv.agregarProducto(new ProductoAlimenticio(Inventario.generarCodigo("FOOD"), "Huevos", 2.50, 30, "08-08-2025", true));
        inv.agregarProducto(new ProductoRopa(Inventario.generarCodigo("ROPA"), "Camiseta", 10, 15, "M", "Algodón"));
        inv.agregarProducto(new ProductoRopa(Inventario.generarCodigo("ROPA"), "Pantalón", 25, 8, "L", "Jeans"));
        inv.agregarProducto(new ProductoRopa(Inventario.generarCodigo("ROPA"), "Chaqueta", 40, 4, "S", "Cuero"));
        inv.agregarProducto(new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Teclado", 20, 20, "Logitec", 12));
        inv.agregarProducto(new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Mouse", 10, 25, "HP", 12));

        // venta buena
        try {
            double total = inv.venderProducto(inv.buscarPorCodigo(inv.listarProductosBajoStock(9999).get(0).getCodigo()).getCodigo(), 1);
            System.out.println("Venta realizada: $" + total);
        } catch (Exception e) {
            System.out.println("Error en venta: " + e.getMessage());
        }

        // venta con stock insuficiente
        try {
            inv.venderProducto(inv.listarProductosBajoStock(5).get(0).getCodigo(), 999);
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        try {
            inv.buscarPorCodigo("No existe");
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // valor total
        System.out.println("Valor total inventario: $" + inv.calcularValorInventario());

        // listar
        System.out.println("Productos con stock< 5:");
        for (Producto p : inv.listarProductosBajoStock(5)) {
            System.out.println(p);
        }

        // ordenear
        inv.ordenarPorPrecio();
        System.out.println("\nInventario ordenado por precio:\n" + inv);
    }
}
