import java.util.ArrayList;

public class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();
    private String nombreTienda;

    public Inventario(String nombreTienda) {
        if (nombreTienda == null || nombreTienda.isEmpty())
            throw new IllegalArgumentException("Nombre de tienda invalido");

        this.nombreTienda = nombreTienda;
    }

    public static String generarCodigo(String categoria) {
        int num = (int)(Math.random() * 9000) + 1000;
        return categoria + "-" + num;
    }

    public void agregarProducto(Producto p) {
        if (p == null)
            throw new NullPointerException("Producto nulo");

        productos.add(p);
    }

    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo))
                return p;
        }
        throw new ProductoNoEncontradoException("Producto no encontrado: " + codigo);
    }

    public double venderProducto(String codigo, int cantidad)
            throws StockInsuficienteException {

        if (cantidad <= 0)
            throw new IllegalArgumentException("Cantidad invalida");

        Producto p = buscarPorCodigo(codigo);

        if (p.getStock() < cantidad)
            throw new StockInsuficienteException("Stock insuficiente");

        p.stock -= cantidad;

        return p.calcularPrecioFinal() * cantidad;
    }

    public double calcularValorInventario() {
        if (productos.isEmpty())
            throw new IllegalStateException("Inventario vacío");

        double total = 0;

        for (Producto p : productos) {
            total += p.calcularPrecioFinal() * p.getStock();
        }
        return total;
    }

    public ArrayList<Producto> listarProductosBajoStock(int minimo) {
        ArrayList<Producto> lista = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() < minimo)
                lista.add(p);
        }
        return lista;
    }

    public void ordenarPorPrecio() {
        for (int i = 0; i < productos.size() - 1; i++) {
            for (int j = i + 1; j < productos.size(); j++) {
                if (productos.get(i).calcularPrecioFinal() > productos.get(j).calcularPrecioFinal()) {
                    Producto aux = productos.get(i);
                    productos.set(i, productos.get(j));
                    productos.set(j, aux);
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Inventario de " + nombreTienda + "\n");
        for (Producto p : productos) {
            sb.append(p).append("\n");
        }
        return sb.toString();
    }
}
