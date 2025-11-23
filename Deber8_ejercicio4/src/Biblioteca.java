import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<MaterialBiblioteca> catalogo = new ArrayList<>();
    private String nombre;

    public Biblioteca(String nombre) {
        if (nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("Nombre invalido");

        this.nombre = nombre;
    }

    public static void validarCodigo(String codigo) throws CodigoInvalidoException {
        if (!(codigo.startsWith("LIB-") || codigo.startsWith("REV-") || codigo.startsWith("DVD-")))
            throw new CodigoInvalidoException("Código invalido: " + codigo);
    }

    public static String generarCodigoAleatorio(String tipo) {
        int n = (int) (Math.random() * 900) + 100;
        return tipo + "-" + n;
    }

    public void agregarMaterial(MaterialBiblioteca m) throws CodigoInvalidoException {
        if (m == null)
            throw new NullPointerException("Material nulo");

        validarCodigo(m.getCodigo());
        catalogo.add(m);
    }

    public MaterialBiblioteca buscarMaterial(String codigo) {
        for (MaterialBiblioteca m : catalogo) {
            if (m.getCodigo().equals(codigo))
                return m;
        }
        throw new MaterialNoEncontradoException("Material no encontrado: " + codigo);
    }

    public void prestarMaterial(String codigo) {
        MaterialBiblioteca m = buscarMaterial(codigo);

        if (m.isPrestado())
            throw new MaterialNoDisponibleException("Material ya está prestado");

        m.prestar();
    }

    public double devolverMaterial(String codigo, int diasRetraso) {
        if (diasRetraso < 0)
            throw new IllegalArgumentException("Días invalidos");

        MaterialBiblioteca m = buscarMaterial(codigo);
        double multa = m.calcularMultaPorRetraso(diasRetraso);
        m.devolver(diasRetraso);
        return multa;
    }

    public void listarMaterialesDisponibles() {
        for (MaterialBiblioteca m : catalogo) {
            if (!m.isPrestado())
                System.out.println(m);
        }
    }

    public void ordenarPorAnio() {
        for (int i = 0; i < catalogo.size() - 1; i++) {
            for (int j = i + 1; j < catalogo.size(); j++) {
                if (catalogo.get(i).calcularTiempoMaximoPrestamo() >
                        catalogo.get(j).calcularTiempoMaximoPrestamo()) {

                    MaterialBiblioteca aux = catalogo.get(i);
                    catalogo.set(i, catalogo.get(j));
                    catalogo.set(j, aux);
                }
            }
        }
    }
}
