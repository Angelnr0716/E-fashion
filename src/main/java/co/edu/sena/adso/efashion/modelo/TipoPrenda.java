package co.edu.sena.adso.efashion.modelo;

/**
 * Tipos de prenda definidos en RF2.4.2 y en la tabla productos.
 */
public enum TipoPrenda {
    CAMISA("Camisa", "Camisas"),
    PANTALON("Pantalón", "Pantalones"),
    BLUSA("Blusa", "Blusas"),
    FALDA("Falda", "Faldas");

    private final String singular;
    private final String plural;

    TipoPrenda(String singular, String plural) {
        this.singular = singular;
        this.plural = plural;
    }

    public String getSingular() {
        return singular;
    }

    public String getPlural() {
        return plural;
    }
}
