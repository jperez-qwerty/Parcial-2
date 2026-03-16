import java.util.Scanner;

public class SistemaGestionEmpleados {

    public static void main(String[] args) {
        Empleados empleados = new Empleados(Constantes.DEFAULT_CAPACIDAD);

        empleados.darAlta(new Empleado("Juan", Cargo.DESARROLLADOR, 50000));
        empleados.darAlta(new Empleado("María", Cargo.DISENADORA, 45000));
        empleados.darAlta(new Empleado("Pedro", Cargo.GERENTE, 60000));

        Scanner scanner = new Scanner(System.in);
        System.out.print(Constantes.PROMPT_PORCENTAJE);
        double porcentaje = scanner.nextDouble();

        empleados.aumentarSalario(porcentaje);

        empleados.mostrarListado();

        scanner.close();
    }
}