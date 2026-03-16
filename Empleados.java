/**
 * Gestión de una lista fija de empleados.
 *
 * <p>Esta clase encapsula un arreglo de {@link Empleado} y operaciones
 * básicas sobre la colección: alta de empleados, aumentos de salario
 * y visualización del listado.</p>
 *
 * <p>Nota: el atributo {@code lista} es un arreglo con capacidad fija y el
 * contador indica cuántos empleados han sido dados de alta.</p>
 */
public class Empleados {

    /**
     * Array que contiene las referencias a los empleados dados de alta.
     *
     * <p>Se expone como atributo público para facilitar el testing/lectura directa
     * en este ejercicio; en aplicaciones reales se recomienda encapsularlo.</p>
     */
    public Empleado[] lista;

    /**
     * Número actual de empleados almacenados en {@link #lista}.
     * Indica la próxima posición libre en el array.
     */
    private int contador;

    /**
     * Crea una instancia de {@code Empleados} con la capacidad indicada.
     *
     * @param capacidad número máximo de empleados que puede contener la lista
     */
    public Empleados(int capacidad) {
        this.lista = new Empleado[capacidad];
        this.contador = 0;
    }

    /**
     * Da de alta un empleado en la lista si hay espacio disponible.
     *
     * <p>Comportamiento actual:
     * - Si hay espacio, añade el empleado en la siguiente posición libre y
     *   aumenta el {@code contador}.
     * - Si no hay espacio, imprime un mensaje usando {@code Constantes.MSG_NO_SPACE}.</p>
     *
     * <p>En ejercicios posteriores se puede añadir validación (nombre, cargo, salario)
     * y lanzar excepciones en caso de datos no válidos.</p>
     *
     * @param e empleado a añadir (si es {@code null} será añadido como null en la lista)
     */
    public void darAlta(Empleado e) {
        if (contador < lista.length) {
            lista[contador++] = e;
        } else {
            System.out.println(Constantes.MSG_NO_SPACE);
        }
    }

    /**
     * Aplica un aumento porcentual al salario de todos los empleados dados de alta.
     *
     * <p>El porcentaje se interpreta como porcentaje directo (por ejemplo, 10.0 equivale a +10%).</p>
     *
     * @param porcentaje porcentaje de aumento (puede ser negativo para reducir salarios)
     */
    public void aumentarSalario(double porcentaje) {
        for (int i = 0; i < contador; i++) {
            Empleado emp = lista[i];
            double nuevoSalario = emp.getSalario() * (1 + porcentaje / 100);
            emp.setSalario(nuevoSalario);
        }
    }

    /**
     * Muestra por consola el listado actual de empleados.
     *
     * <p>Imprime primero el mensaje {@code Constantes.MSG_LISTA_EMPLEADOS} y,
     * a continuación, la representación {@link Empleado#toString()} de cada empleado
     * almacenado (hasta {@code contador}).</p>
     */
    public void mostrarListado() {
        System.out.println(Constantes.MSG_LISTA_EMPLEADOS);
        for (int i = 0; i < contador; i++) {
            System.out.println(lista[i]);
        }
    }
}