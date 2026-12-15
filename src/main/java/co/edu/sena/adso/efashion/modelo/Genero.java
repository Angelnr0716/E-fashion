package co.edu.sena.adso.efashion.modelo;

/**
 * Género objetivo de las prendas en el catálogo de E-Fashion.
 */
public enum Genero {
    M("Hombre"),
    F("Mujer"),
    UNISEX("Unisex");

    private final String etiqueta;

    Genero(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
