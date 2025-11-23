public class Main {
    public static void main(String[] args) {

        // probar errores
        try {
            new Libro("", "Titulo", "Autor", 1990, 100, "Editorial", false);
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        try {
            new Revista("REV-100", "Titulo", "Autor", 500, 1, "Enero", false);
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        Biblioteca b = new Biblioteca("Biblioteca POO");

        try {
            b.agregarMaterial(new Libro(Biblioteca.generarCodigoAleatorio("LIB"), "Libro 1", "Autor 1", 2000, 350, "EPN", false));
            b.agregarMaterial(new Libro(Biblioteca.generarCodigoAleatorio("LIB"), "Libro 2", "Autor 2", 2012, 150, "UCE", true));

            b.agregarMaterial(new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Revista 1", "Autor 3", 2018, 5, "Junio", false));
            b.agregarMaterial(new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Revista 2", "Autor 4", 2020, 3, "Abril", true));

            b.agregarMaterial(new DVD(Biblioteca.generarCodigoAleatorio("DVD"), "DVD 1", "Autor 5", 2015, 120, "Acción", true));
            b.agregarMaterial(new DVD(Biblioteca.generarCodigoAleatorio("DVD"), "DVD 2", "Autor 6", 2018, 90, "Drama", false));

            b.agregarMaterial(new Libro(Biblioteca.generarCodigoAleatorio("LIB"), "Libro 3", "Autor 7", 2005, 200, "PUCE", false));
            b.agregarMaterial(new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Revista 3", "Autor 8", 2010, 6, "Mayo", false));

        } catch (Exception e) {
            System.out.println("Error al agregar: " + e.getMessage());
        }

        // prestamos
        MaterialBiblioteca m1 = b.buscarMaterial(b.generarCodigoAleatorio("LIB"));
        // Este solo es para mostrar error de inexistente
        try {
            b.prestarMaterial("No existe");
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        // mostrar materiales disponibles
        System.out.println("Materiales disponibles:");
        b.listarMaterialesDisponibles();

        // devolver con multa
        try {
            System.out.println("Multa: $" + b.devolverMaterial(
                    b.buscarMaterial(b.generarCodigoAleatorio("LIB")).getCodigo(), 5));
        } catch (Exception e) {
            System.out.println("Error devolución: " + e.getMessage());
        }

        // ordenar
        b.ordenarPorAnio();
        System.out.println("Materiales ordenados por año:");
        b.listarMaterialesDisponibles();
    }
}
