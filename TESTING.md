# Sistema de Gestión de Empleados — Documentación y TESTING

## Información general
- Proyecto: Sistema de Gestión de Empleados (ejercicio / examen).
- Autor: Estudiante (Examen).
- Versión: 1.0

## Resumen del proyecto
Pequeña aplicación que gestiona una lista fija de empleados: alta, aumento salarial y listado. Diseño didáctico con:
- Empleado.java — modelo (nombre, cargo, salario).
- Cargo.java — enumeración de cargos válidos.
- Empleados.java — gestión de la colección (alta, aumentarSalario, mostrarListado).
- Constantes.java — textos y números constantes.
- sistemaGestionEmpleados.java — clase con main.
- EmpleadoValidationTest.java — tests JUnit 5 (esperan validación en darAlta).
- TESTING.md — este documento (criterios y casos de prueba).

## Compilar y ejecutar (Windows)
1. Abrir terminal y situarse en el proyecto:
   cd "d:\DATA2\Examen Entornos Segunda Evaluacion"
2. Compilar:
   javac *.java
3. Ejecutar:
   java SistemaGestionEmpleados

## Ejecutar tests (JUnit 5)
- Usar IDE con soporte JUnit 5 o el junit-platform-console-standalone.jar:
  java -jar junit-platform-console-standalone.jar -cp . --scan-class-path
- Nota: los tests suponen que Empleados.darAlta valida y lanza IllegalArgumentException para entradas no válidas.

---

# TESTING — Análisis de Caja Negra para la clase Empleado

Objetivo: definir criterios de aceptación y casos de prueba (válidos / no válidos) para los tres atributos de Empleado: nombre, cargo y salario.

Convenciones usadas
- Valores válidos para cargo: los definidos en la enumeración Cargo -> DESARROLLADOR, DISENADORA, GERENTE.
- Salario mínimo por convenio (decisión de prueba): 15.000. Ajustable según requisitos.
- Resultado esperado al no cumplir validación: rechazo de creación/alta del empleado (p. ej. lanzar IllegalArgumentException) y no añadir a la lista.

---

## 1) Análisis de parámetros

| Parámetro | Tipo | Reglas de aceptación | Valores representativos | Observaciones |
|---|---:|---|---|---|
| nombre | String | No vacío; al menos 2 palabras (nombre y apellido); cada palabra contiene letras | "Juan Pérez", "María López" | Trim antes de validar; rechazar cadenas sólo con espacios o una sola palabra |
| cargo | Enum | Debe ser uno de los valores de {@code Cargo} | Cargo.DESARROLLADOR, Cargo.DISENADORA | Si la entrada es texto, normalizar e intentar mapear a enum; rechazar nulo |
| salario | double | No negativo; >= SALARIO_CONVENIO (15.000) | 15000.0, 45000.0 | Rechazar 0.0 si el convenio lo exige; validar numérico |

---

## 2) Casos válidos

| ID | Descripción | Entrada (Nombre / Cargo / Salario) | Resultado esperado |
|---|---|---|---|
| V1 | Empleado estándar | "Juan Pérez" / DESARROLLADOR / 50000.0 | Alta aceptada; empleado añadido |
| V2 | Nombre con varias palabras | "Ana María Gómez" / DISENADORA / 30000.0 | Alta aceptada |
| V3 | Cargo en enum | "Pedro López" / GERENTE / 60000.0 | Alta aceptada |
| V4 | Salario justo en convenio | "Luis Martín" / DESARROLLADOR / 15000.0 | Alta aceptada (límite incluido) |
| V5 | Nombre con acentos y espacios extra | "  María Núñez  " / DISENADORA / 20000.0 | Alta aceptada tras trim |
| V6 | Salario alto | "Sofía Ruiz" / GERENTE / 120000.0 | Alta aceptada |

---

## 3) Casos no válidos

| ID | Descripción | Entrada (Nombre / Cargo / Salario) | Resultado esperado |
|---|---|---|---|
| NV1 | Nombre vacío | "" / DESARROLLADOR / 30000.0 | Rechazado — "Nombre inválido: vacío" |
| NV2 | Nombre una sola palabra | "Juan" / DISENADORA / 30000.0 | Rechazado — "Nombre inválido: debe contener nombre y apellido" |
| NV3 | Nombre sólo espacios | "   " / GERENTE / 40000.0 | Rechazado — "Nombre inválido: vacío tras trim" |
| NV4 | Cargo no existente / nulo | "Laura Pérez" / null / 35000.0 | Rechazado — "Cargo no reconocido" |
| NV5 | Salario negativo | "Iván Ruiz" / DESARROLLADOR / -1000.0 | Rechazado — "Salario inválido: negativo" |
| NV6 | Salario por debajo del convenio | "Marta Gil" / DISENADORA / 12000.0 | Rechazado — "Salario por debajo del convenio (mínimo 15000.0)" |
| NV7 | Salario cero | "Carlos Vega" / GERENTE / 0.0 | Rechazado — "Salario por debajo del convenio" |
| NV8 | Múltiples errores | "" / "ADMIN" / 20000.0 | Rechazado — reportar todos los errores detectados |

---

## Notas de ejecución de pruebas
- Para cada caso comprobar:
  1) la validación devuelve el resultado esperado (acepta/rechaza),
  2) en aceptación, el empleado queda en Empleados.lista (contador incrementado),
  3) en rechazo, no se añade y se lanza IllegalArgumentException con mensaje claro.
- Probar límites (15000.0 exacto, 14999.99).
- Si la entrada de cargo proviene de texto, incluir pruebas de normalización (mayúsc./minúsc.) y mapeo a {@code Cargo.fromString}.

Fin