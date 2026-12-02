package psp.programa7;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;

/** Ejecuta los casos de prueba y muestra valores esperados contra obtenidos. */
public final class Main {
    private static final double RELATIVE_TOLERANCE = 1e-5;
    private static final String LINE = "=".repeat(70);

    private Main() {
    }

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            throw new IllegalArgumentException("Uso: Main <prueba.txt> [mas archivos]");
        }
        int failures = 0;
        for (String arg : args) {
            failures += run(TestCase.read(Path.of(arg)));
        }
        System.out.println(LINE);
        if (failures > 0) {
            throw new IllegalStateException(failures + " valor(es) no coinciden con lo esperado.");
        }
        System.out.println("Ejecucion terminada: todos los valores con referencia coinciden.");
    }

    static int run(TestCase test) {
        Map<String, Double> results = Regression.analyze(test.x(), test.y(), test.xk());
        System.out.println(LINE);
        System.out.println(test.title());
        System.out.println("n = " + test.x().length + ", xk = " + test.xk());
        System.out.printf("%-10s %18s %18s  %s%n", "Parametro", "Esperado", "Obtenido", "Estado");

        int failures = 0;
        for (Map.Entry<String, Double> result : results.entrySet()) {
            Double expected = test.expected().get(result.getKey());
            String shown = "n/a";
            String status = "-";
            if (expected != null) {
                boolean ok = matches(expected, result.getValue());
                shown = format(expected);
                status = ok ? "OK" : "FALLO";
                failures += ok ? 0 : 1;
            }
            System.out.printf("%-10s %18s %18s  %s%n",
                    result.getKey(), shown, format(result.getValue()), status);
        }
        return failures;
    }

    static boolean matches(double expected, double actual) {
        return Math.abs(actual - expected) <= Math.abs(expected) * RELATIVE_TOLERANCE;
    }

    private static String format(double value) {
        return String.format(Locale.ROOT, "%.9g", value);
    }
}
