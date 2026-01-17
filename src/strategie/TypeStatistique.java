package strategie;

public enum TypeStatistique {

    MOYENNE(1, "Moyenne"),
    MEDIANE(2, "Médiane"),
    ECART_TYPE(3, "Écart-Type"),
    CORRELATION(4, "Corrélation"),
    REGRESSION(5, "Régression Linéaire");

    private final int code;
    private final String label;

    TypeStatistique(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public int getCode() { return code; }
    public String getLabel() { return label; }

    public static TypeStatistique fromCode(int code) {
        for (TypeStatistique t : values()) {
            if (t.code == code) return t;
        }
        return null;
    }
}
