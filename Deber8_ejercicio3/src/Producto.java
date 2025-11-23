public abstract class Producto {
    private String codigo;
    private String nombre;
    protected double precioBase;
    protected int stock;

    public Producto(String codigo, String nombre, double precioBase, int stock) {
        if (codigo == null || codigo.isEmpty())
            throw new IllegalArgumentException("Código invalido");

        if (nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("Nombre invalido");

        if (precioBase <= 0)
            throw new PrecioInvalidoException("Precio invalido");

        if (stock < 0)
            throw new IllegalArgumentException("Stock invalido");

        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getStock() {
        return stock;
    }

    public abstract double calcularPrecioFinal();

    @Override
    public String toString() {
        return codigo + " - " + nombre + " | Precio base: $" + precioBase + " | Stock: " + stock;
    }
}
