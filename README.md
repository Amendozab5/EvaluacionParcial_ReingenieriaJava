# Evaluación parcial: ingeniería inversa y reingeniería en Java

Recuperación, corrección y validación de **Sistema de Gestión Contable v1.0**, una aplicación de escritorio Java Swing distribuida únicamente como archivo `.jar`.

**Repositorio:** <https://github.com/Amendozab5/EvaluacionParcial_ReingenieriaJava>

## Resultado

Se recuperaron seis clases con JD-GUI 1.6.6, se reconstruyó el proyecto en VS Code y se corrigieron **cinco errores de cálculo en cinco métodos**. La clase `Main` conserva la interfaz, las reglas, las validaciones, el formato de salida y el despacho hacia los módulos de cálculo.

| # | Clase y método | Error identificado | Corrección aplicada | Caso por defecto: antes → después |
|---|---|---|---|---|
| 1 | `contable.Facturacion.calcular` | El IVA del 15 % se calculaba sobre el subtotal y no sobre la base imponible. | Calcular `baseImponible = subtotal - descuento` y aplicar el IVA a esa base. | `$525.00` → **`$517.50`** |
| 2 | `contable.Descuentos.calcular` | El descuento porcentual se sumaba al precio. | Restar al precio el valor del descuento porcentual. | `$110.00` → **`$90.00`** |
| 3 | `contable.Nomina.calcular` | El aporte personal se sumaba al sueldo. | Restar el aporte al sueldo. | `$660.00` → **`$540.00`** |
| 4 | `contable.Inventario.calcular` | Las unidades vendidas se sumaban al stock. | Restar las unidades vendidas al stock inicial. | `120 unidades` → **`80 unidades`** |
| 5 | `contable.Utilidades.calcular` | Los gastos se sumaban a los ingresos. | Restar los gastos a los ingresos. | `$1400.00` → **`$600.00`** |

## Estructura del repositorio

| Ruta | Contenido |
|---|---|
| `SistemaGestionContable/` | Proyecto Java completo con estructura de proyecto Ant para abrir, compilar y ejecutar desde Apache NetBeans. |
| `SistemaGestionContable/src/contable/` | Código fuente reconstruido y corregido: seis clases, sin dependencias externas. |
| `SistemaGestionContable/dist/SistemaGestionContable.jar` | JAR corregido y ejecutable; manifiesto con `Main-Class: contable.Main`. |
| `original/SistemaGestionContable.jar` | Respaldo del JAR original sin modificar, conservado como evidencia. |
| `pruebas/VerificadorCalculos.java` | Verificador independiente de 20 casos: cinco módulos con cuatro casos cada uno. |
| `capturas/` | Capturas originales de la aplicación, JD-GUI, VS Code, compilación, empaquetado y pruebas. |
| `capturas/informe/` | Recortes y anotaciones empleados en el informe; los originales no se alteran. |
| `docs/` | Informe final en PDF y su versión editable en DOCX, con plantilla institucional y fuentes Nexa. |

## Abrir, compilar y ejecutar en Apache NetBeans

1. Abra Apache NetBeans (se utilizó JDK 21).
2. Seleccione **File > Open Project** y abra la carpeta `SistemaGestionContable`.
3. Ejecute **Clean and Build Project** (`Shift+F11`). NetBeans compila las seis clases y regenera `dist/SistemaGestionContable.jar`.
4. Ejecute **Run Project** (`F6`) o abra el JAR incluido.

El proyecto declara `javac.source=21`, `javac.target=21` y `main.class=contable.Main`. No requiere bibliotecas externas ni ajustes adicionales de classpath.

## Compilar y ejecutar desde el terminal de VS Code

Los comandos se ejecutan desde la raíz del repositorio en PowerShell:

```powershell
New-Item -ItemType Directory -Force -Path SistemaGestionContable\build\classes, SistemaGestionContable\dist
javac -encoding UTF-8 -d SistemaGestionContable\build\classes SistemaGestionContable\src\contable\*.java
jar --create --file SistemaGestionContable\dist\SistemaGestionContable.jar --main-class contable.Main -C SistemaGestionContable\build\classes .
java -jar SistemaGestionContable\dist\SistemaGestionContable.jar
```

## Validación

El verificador usa únicamente la biblioteca estándar de Java y se ejecuta en modo fuente con JDK 21:

```powershell
java -cp SistemaGestionContable\dist\SistemaGestionContable.jar pruebas\VerificadorCalculos.java SistemaGestionContable\dist\SistemaGestionContable.jar
```

Resultado con el JAR corregido: **20/20 pruebas superadas**. La misma verificación contra `original/SistemaGestionContable.jar` produce **14 fallas de 20 casos** (6 aciertos accidentales en entradas con segundo valor cero): quedan afectados los cinco módulos.

| Módulo | Casos | Original | Corregido |
|---|---:|---:|---:|
| Facturación | 4 | 1 acierto / 3 fallas | 4 aciertos |
| Descuentos | 4 | 1 acierto / 3 fallas | 4 aciertos |
| Nómina | 4 | 1 acierto / 3 fallas | 4 aciertos |
| Inventario | 4 | 2 aciertos / 2 fallas | 4 aciertos |
| Utilidades | 4 | 1 acierto / 3 fallas | 4 aciertos |
| **Total** | **20** | **6 aciertos / 14 fallas** | **20 aciertos** |

También se ejecutaron las cinco pruebas funcionales sobre la interfaz del JAR corregido y se comprobaron la validación numérica y el botón **Limpiar**.

## Evidencias principales

- Aplicación original: `capturas/01_original_facturacion_inicial.png` y `capturas/02_original_facturacion_525.png` a `capturas/06_original_utilidades_1400.png`.
- Código recuperado: `capturas/jd-gui_*.png` (reglas de `Main` y los cinco métodos defectuosos).
- Reingeniería: `capturas/vscode_*_corregido.png` y `capturas/vscode_main_validacion_despacho.png`.
- Compilación, empaquetado y pruebas: `capturas/vscode_compilacion_exitosa.png`, `capturas/vscode_jar_generado.png`, `capturas/vscode_pruebas_original_fallan.png`, `capturas/vscode_pruebas_corregidas_20de20.png` y `capturas/vscode_lanzamiento_jar.png`.
- Verificación funcional del JAR corregido: `capturas/07_corregida_facturacion_517_50.png` a `capturas/11_corregida_utilidades_600.png`.
- Controles de regresión: `capturas/12_validacion_numerica_mensaje.png`, `capturas/13_validacion_mensaje_resultado_vacio.png` y `capturas/14_limpiar_campos.png`.

El informe PDF se encuentra en [`docs/EvaluacionParcial_ReingenieriaJava_Angello_Mendoza.pdf`](docs/EvaluacionParcial_ReingenieriaJava_Angello_Mendoza.pdf).
