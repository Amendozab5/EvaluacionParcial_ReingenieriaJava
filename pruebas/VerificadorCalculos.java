import contable.Descuentos;
import contable.Facturacion;
import contable.Inventario;
import contable.Nomina;
import contable.Utilidades;
import java.util.Locale;

/**
 * Verificador independiente de los cinco módulos de cálculo.
 * No requiere bibliotecas externas: se ejecuta con JDK 21 en modo fuente.
 */
public class VerificadorCalculos {

    private static int total = 0;
    private static int superadas = 0;

    private static void comprobar(String modulo, String caso,
            double esperado, double obtenido) {
        total++;
        boolean ok = Math.abs(esperado - obtenido) < 1.0E-9;
        if (ok) {
            superadas++;
        }
        System.out.printf(Locale.US, "[%s] %-12s | %-47s | esperado=%10.4f | obtenido=%10.4f%n",
                ok ? "OK" : "FALLA", modulo, caso, esperado, obtenido);
    }

    public static void main(String[] args) {
        System.out.println("VERIFICACION DE CALCULOS - SISTEMA DE GESTION CONTABLE");
        System.out.println("JAR analizado: " + (args.length > 0 ? args[0] : "(clase en classpath)"));
        System.out.println("-----------------------------------------------------------------------------------------------");

        // 1. Facturación: total = (subtotal - descuento) + 15 % de la base imponible.
        comprobar("Facturacion", "500 - 50 (caso por defecto)", 517.50,
                Facturacion.calcular(500.00, 50.00));
        comprobar("Facturacion", "100 - 0 (sin descuento)", 115.00,
                Facturacion.calcular(100.00, 0.00));
        comprobar("Facturacion", "500 - 500 (base imponible cero)", 0.00,
                Facturacion.calcular(500.00, 500.00));
        comprobar("Facturacion", "120.50 - 20.50 (base 100.00)", 115.00,
                Facturacion.calcular(120.50, 20.50));

        // 2. Descuentos: precio final = precio - precio * porcentaje / 100.
        comprobar("Descuentos", "100.00, 10 % (caso por defecto)", 90.00,
                Descuentos.calcular(100.00, 10.00));
        comprobar("Descuentos", "80.00, 0 % (sin descuento)", 80.00,
                Descuentos.calcular(80.00, 0.00));
        comprobar("Descuentos", "50.00, 100 % (descuento total)", 0.00,
                Descuentos.calcular(50.00, 100.00));
        comprobar("Descuentos", "79.99, 25 % (precio fraccionario)", 59.9925,
                Descuentos.calcular(79.99, 25.00));

        // 3. Nómina: sueldo neto = sueldo - aporte personal.
        comprobar("Nomina", "600.00 - 60.00 (caso por defecto)", 540.00,
                Nomina.calcular(600.00, 60.00));
        comprobar("Nomina", "800.00 - 0.00 (sin aporte)", 800.00,
                Nomina.calcular(800.00, 0.00));
        comprobar("Nomina", "500.00 - 500.00 (aporte total)", 0.00,
                Nomina.calcular(500.00, 500.00));
        comprobar("Nomina", "1234.56 - 150.25 (valores decimales)", 1084.31,
                Nomina.calcular(1234.56, 150.25));

        // 4. Inventario: stock final = stock inicial - unidades vendidas.
        comprobar("Inventario", "100 - 20 (caso por defecto)", 80.00,
                Inventario.calcular(100.00, 20.00));
        comprobar("Inventario", "50 - 0 (sin ventas)", 50.00,
                Inventario.calcular(50.00, 0.00));
        comprobar("Inventario", "250 - 250 (todo vendido)", 0.00,
                Inventario.calcular(250.00, 250.00));
        comprobar("Inventario", "0 - 0 (sin existencias)", 0.00,
                Inventario.calcular(0.00, 0.00));

        // 5. Utilidades: utilidad = ingresos - gastos.
        comprobar("Utilidades", "1000.00 - 400.00 (caso por defecto)", 600.00,
                Utilidades.calcular(1000.00, 400.00));
        comprobar("Utilidades", "750.00 - 0.00 (sin gastos)", 750.00,
                Utilidades.calcular(750.00, 0.00));
        comprobar("Utilidades", "500.00 - 500.00 (equilibrio)", 0.00,
                Utilidades.calcular(500.00, 500.00));
        comprobar("Utilidades", "250.75 - 75.25 (valores decimales)", 175.50,
                Utilidades.calcular(250.75, 75.25));

        System.out.println("-----------------------------------------------------------------------------------------------");
        System.out.printf(Locale.US, "RESUMEN: %d/%d pruebas superadas; %d fallidas.%n",
                superadas, total, total - superadas);
        System.out.println("Modulos verificados: Facturacion, Descuentos, Nomina, Inventario y Utilidades.");
        if (superadas != total) {
            System.exit(1);
        }
    }
}
