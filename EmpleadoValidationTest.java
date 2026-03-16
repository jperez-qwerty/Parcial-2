import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoValidationTest {

    private static final double SALARIO_CONVENIO = 15000.0;
    private Empleados empleados;

    @BeforeEach
    void setUp() {
        empleados = new Empleados(20);
    }

    /* Helpers */
    private boolean existeEmpleadoConNombre(String nombre) {
        if (empleados.lista == null) return false;
        for (Empleado e : empleados.lista) {
            if (e == null) continue;
            if (e.getNombre() != null && e.getNombre().trim().equals(nombre.trim())) return true;
        }
        return false;
    }

    /* ---------- Casos válidos (deben añadirse correctamente) ---------- */

    @Test
    void V1_empleadoEstandar_seAñade() {
        Empleado e = new Empleado("Juan Pérez", Cargo.DESARROLLADOR, 50000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Juan Pérez"), "Empleado estándar no fue añadido");
    }

    @Test
    void V2_nombreVariasPalabras_seAñade() {
        Empleado e = new Empleado("Ana María Gómez", Cargo.DISENADORA, 30000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Ana María Gómez"));
    }

    @Test
    void V3_cargoEnEnum_seAñade() {
        Empleado e = new Empleado("Pedro López", Cargo.GERENTE, 60000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Pedro López"));
    }

    @Test
    void V4_salarioEnConvenio_seAñade() {
        Empleado e = new Empleado("Luis Martín", Cargo.DESARROLLADOR, SALARIO_CONVENIO);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Luis Martín"));
    }

    @Test
    void V5_nombreConAcentosYEspaciosExtra_seAñade() {
        Empleado e = new Empleado("  María Núñez  ", Cargo.DISENADORA, 20000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("María Núñez"));
    }

    @Test
    void V6_salarioAlto_seAñade() {
        Empleado e = new Empleado("Sofía Ruiz", Cargo.GERENTE, 120000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Sofía Ruiz"));
    }

    /* ---------- Casos no válidos (según especificación: deben rechazarse) ----------
       Nota: las siguientes pruebas asumen que el método darAlta lanzará
       IllegalArgumentException cuando los datos no cumplen las reglas de aceptación.
       Si actualmente no lanza excepciones, estas pruebas fallarán hasta que se
       implemente la validación en el código productivo.
    */

    @Test
    void NV1_nombreVacio_debeRechazarAlta() {
        Empleado e = new Empleado("", Cargo.DESARROLLADOR, 30000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV2_nombreUnaSolaPalabra_debeRechazarAlta() {
        Empleado e = new Empleado("Juan", Cargo.DISENADORA, 30000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV3_nombreSoloEspacios_debeRechazarAlta() {
        Empleado e = new Empleado("   ", Cargo.GERENTE, 40000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV4_cargoNoExistente_debeRechazarAlta() {
        // Si la entrada de cargo es textual en el futuro, la validación debe detectar valores no válidos.
        // Aquí se simula el escenario construyendo un Empleado con cargo nulo para representar un cargo inválido.
        Empleado e = new Empleado("Laura Pérez", null, 35000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV5_salarioNegativo_debeRechazarAlta() {
        Empleado e = new Empleado("Iván Ruiz", Cargo.DESARROLLADOR, -1000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV6_salarioPorDebajoConvenio_debeRechazarAlta() {
        Empleado e = new Empleado("Marta Gil", Cargo.DISENADORA, 12000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV7_salarioCero_debeRechazarAlta() {
        Empleado e = new Empleado("Carlos Vega", Cargo.GERENTE, 0.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV8_multiplosErrores_debeRechazarAltaYReportarErrores() {
        Empleado e = new Empleado("", null, 20000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }
}
```// filepath: d:\DATA2\Examen Entornos Segunda Evaluacion\EmpleadoValidationTest.java
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoValidationTest {

    private static final double SALARIO_CONVENIO = 15000.0;
    private Empleados empleados;

    @BeforeEach
    void setUp() {
        empleados = new Empleados(20);
    }

    /* Helpers */
    private boolean existeEmpleadoConNombre(String nombre) {
        if (empleados.lista == null) return false;
        for (Empleado e : empleados.lista) {
            if (e == null) continue;
            if (e.getNombre() != null && e.getNombre().trim().equals(nombre.trim())) return true;
        }
        return false;
    }

    /* ---------- Casos válidos (deben añadirse correctamente) ---------- */

    @Test
    void V1_empleadoEstandar_seAñade() {
        Empleado e = new Empleado("Juan Pérez", Cargo.DESARROLLADOR, 50000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Juan Pérez"), "Empleado estándar no fue añadido");
    }

    @Test
    void V2_nombreVariasPalabras_seAñade() {
        Empleado e = new Empleado("Ana María Gómez", Cargo.DISENADORA, 30000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Ana María Gómez"));
    }

    @Test
    void V3_cargoEnEnum_seAñade() {
        Empleado e = new Empleado("Pedro López", Cargo.GERENTE, 60000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Pedro López"));
    }

    @Test
    void V4_salarioEnConvenio_seAñade() {
        Empleado e = new Empleado("Luis Martín", Cargo.DESARROLLADOR, SALARIO_CONVENIO);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Luis Martín"));
    }

    @Test
    void V5_nombreConAcentosYEspaciosExtra_seAñade() {
        Empleado e = new Empleado("  María Núñez  ", Cargo.DISENADORA, 20000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("María Núñez"));
    }

    @Test
    void V6_salarioAlto_seAñade() {
        Empleado e = new Empleado("Sofía Ruiz", Cargo.GERENTE, 120000.0);
        empleados.darAlta(e);
        assertTrue(existeEmpleadoConNombre("Sofía Ruiz"));
    }

    /* ---------- Casos no válidos (según especificación: deben rechazarse) ----------
       Nota: las siguientes pruebas asumen que el método darAlta lanzará
       IllegalArgumentException cuando los datos no cumplen las reglas de aceptación.
       Si actualmente no lanza excepciones, estas pruebas fallarán hasta que se
       implemente la validación en el código productivo.
    */

    @Test
    void NV1_nombreVacio_debeRechazarAlta() {
        Empleado e = new Empleado("", Cargo.DESARROLLADOR, 30000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV2_nombreUnaSolaPalabra_debeRechazarAlta() {
        Empleado e = new Empleado("Juan", Cargo.DISENADORA, 30000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV3_nombreSoloEspacios_debeRechazarAlta() {
        Empleado e = new Empleado("   ", Cargo.GERENTE, 40000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV4_cargoNoExistente_debeRechazarAlta() {
        // Si la entrada de cargo es textual en el futuro, la validación debe detectar valores no válidos.
        // Aquí se simula el escenario construyendo un Empleado con cargo nulo para representar un cargo inválido.
        Empleado e = new Empleado("Laura Pérez", null, 35000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV5_salarioNegativo_debeRechazarAlta() {
        Empleado e = new Empleado("Iván Ruiz", Cargo.DESARROLLADOR, -1000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV6_salarioPorDebajoConvenio_debeRechazarAlta() {
        Empleado e = new Empleado("Marta Gil", Cargo.DISENADORA, 12000.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV7_salarioCero_debeRechazarAlta() {
        Empleado e = new Empleado("Carlos Vega", Cargo.GERENTE, 0.0);
        assertThrows(IllegalArgumentException.class, () -> empleados.darAlta(e));
    }

    @Test
    void NV8_multiplosErrores_debeRechazarAltaYReportarErrores() {
        Empleado e = new Empleado("", null, 20000.0);
        assertThrows(IllegalArgumentException.class, () -