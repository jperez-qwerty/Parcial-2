/**
 * Representa a un empleado de la empresa.
 *
 * <p>Esta clase encapsula los datos básicos de un empleado:
 * nombre, cargo (usando la enumeración {@link Cargo}) y salario.</p>
 *
 * <p>Se proporcionan getters y setters para acceder y modificar los campos.</p>
 */
public class Empleado {

    /**
     * Nombre completo del empleado.
     * Ejemplo: "Juan Pérez".
     */
    private String nombre;

    /**
     * Cargo profesional del empleado según la enumeración {@link Cargo}.
     * Puede ser {@code null} si no se ha asignado o no es válido.
     */
    private Cargo cargo;

    /**
     * Salario del empleado en la unidad monetaria del sistema.
     * Valor numérico doble; puede ser 0.0 si no se ha establecido.
     */
    private double salario;

    /**
     * Construye un nuevo empleado con los datos especificados.
     *
     * @param nombre  nombre completo del empleado (puede contener espacios y acentos)
     * @param cargo   cargo del empleado según {@link Cargo} (puede ser {@code null})
     * @param salario salario numérico del empleado
     */
    public Empleado(String nombre, Cargo cargo, double salario) {
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
    }

    /**
     * Devuelve el nombre del empleado.
     *
     * @return el nombre (puede ser {@code null} o cadena vacía)
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna o modifica el nombre del empleado.
     *
     * @param nombre nuevo nombre completo
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el cargo del empleado.
     *
     * @return el {@link Cargo} asignado, o {@code null} si no hay ninguno
     */
    public Cargo getCargo() {
        return cargo;
    }

    /**
     * Asigna o modifica el cargo del empleado.
     *
     * @param cargo nuevo cargo (puede ser {@code null})
     */
    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    /**
     * Devuelve el salario actual del empleado.
     *
     * @return salario como {@code double}
     */
    public double getSalario() {
        return salario;
    }

    /**
     * Establece el salario del empleado.
     *
     * @param salario nuevo salario (valores negativos no son validados aquí)
     */
    public void setSalario(double salario) {
        this.salario = salario;
    }

    /**
     * Representación textual del empleado para salida por consola.
     *
     * <p>Utiliza las constantes definidas en {@code Constantes} para formar la cadena.</p>
     *
     * @return cadena con la información del empleado
     */
    @Override
    public String toString() {
        String cargoStr = (cargo != null ? cargo.getDisplayName() : Constantes.EMPLEADO_NA);
        return Constantes.EMPLEADO_PREFIX
                + Constantes.LABEL_NOMBRE + nombre
                + Constantes.LABEL_CARGO + cargoStr
                + Constantes.LABEL_SALARIO + salario
                + Constantes.SEP_END
                + Constantes.EMPLEADO_SUFFIX;
    }
}
