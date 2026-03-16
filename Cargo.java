/**
 * Enumeración de los posibles cargos profesionales en la empresa.
 *
 * <p>Cada valor tiene asociada una representación legible {@code displayName}
 * que puede utilizarse en interfaces o {@code toString} para presentar el cargo.</p>
 */
public enum Cargo {

    /**
     * Desarrollador de software.
     */
    DESARROLLADOR("Desarrollador"),

    /**
     * Diseñadora (diseño gráfico / UX).
     */
    DISENADORA("Diseñadora"),

    /**
     * Puesto de gerencia.
     */
    GERENTE("Gerente");

    /**
     * Nombre legible del cargo para mostrar en pantalla.
     */
    private final String displayName;

    /**
     * Constructor interno de la enumeración.
     *
     * @param displayName texto representativo del cargo
     */
    Cargo(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Devuelve el nombre legible del cargo.
     *
     * @return cadena con el nombre de visualización
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Convierte una cadena de texto en el valor correspondiente de {@link Cargo}.
     *
     * <p>La búsqueda se realiza comparando {@code displayName} y el nombre del
     * enum ({@link #name()}) de forma case-insensitive.</p>
     *
     * @param s texto que representa un cargo (puede ser {@code null})
     * @return el {@link Cargo} correspondiente, o {@code null} si la entrada es {@code null}
     * @throws IllegalArgumentException si no se reconoce la cadena como un cargo válido
     */
    public static Cargo fromString(String s) {
        if (s == null) return null;
        for (Cargo c : values()) {
            if (c.displayName.equalsIgnoreCase(s) || c.name().equalsIgnoreCase(s)) return c;
        }
        throw new IllegalArgumentException("Cargo no reconocido: " + s);
    }
}