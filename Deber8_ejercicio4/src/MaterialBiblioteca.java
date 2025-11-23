public abstract class MaterialBiblioteca {
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    protected boolean estaPrestado;

    public MaterialBiblioteca(String codigo, String titulo, String autor, int anioPublicacion) {
        if (codigo == null || codigo.isEmpty())
            throw new IllegalArgumentException("Código invalido");

        if (titulo == null || titulo.isEmpty())
            throw new IllegalArgumentException("Título invalido");

        if (autor == null || autor.isEmpty())
            throw new IllegalArgumentException("Autor invalido");

        if (anioPublicacion < 1000 || anioPublicacion > 2025)
            throw new IllegalArgumentException("Año invalido");

        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.estaPrestado = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isPrestado() {
        return estaPrestado;
    }

    public void prestar() {
        if (estaPrestado)
            throw new MaterialNoDisponibleException("Material ya prestado");

        estaPrestado = true;
    }

    public void devolver(int diasRetraso) {
        if (diasRetraso < 0)
            throw new IllegalArgumentException("días de retraso invalidos");

        estaPrestado = false;
    }

    public abstract double calcularMultaPorRetraso(int diasRetraso);

    public abstract int calcularTiempoMaximoPrestamo();

    @Override
    public String toString() {
        return codigo + " - " + titulo + " - " + autor + " (" + anioPublicacion + ")"
                + (estaPrestado ? " Prestado" : " Disponible");
    }
}
