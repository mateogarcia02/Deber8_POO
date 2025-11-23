public class DVD extends MaterialBiblioteca {
    private int duracionMinutos;
    private String genero;
    private boolean tieneSubtitulos;

    public DVD(String codigo, String titulo, String autor, int anioPublicacion,
               int duracionMinutos, String genero, boolean tieneSubtitulos) {
        super(codigo, titulo, autor, anioPublicacion);

        if (duracionMinutos <= 0)
            throw new IllegalArgumentException("Duración invalida");

        if (genero == null || genero.isEmpty())
            throw new IllegalArgumentException("genero invalido");

        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
        this.tieneSubtitulos = tieneSubtitulos;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0)
            throw new IllegalArgumentException("Días invalidos");

        return diasRetraso * 1.50;
    }

    // SOBRECARGA
    public double calcularMultaPorRetraso(int diasRetraso, boolean esEstreno) {
        double multa = calcularMultaPorRetraso(diasRetraso);
        return esEstreno ? multa * 2 : multa;
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        return 3;
    }
}

