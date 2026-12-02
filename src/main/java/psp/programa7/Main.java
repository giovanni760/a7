package psp.programa7;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Ejecuta los casos de prueba y muestra valores esperados contra obtenidos. */
public final class Main {
    private static final double RELATIVE_TOLERANCE = 1e-5;
    private static final String LINE = "=".repeat(70);

    private Main() {
    }

    /** Sin argumentos corre test1..test4; si no, solo las indicadas (ej. "test1 test3"). */
    public static void main(String[] args) {
        Collection<TestCase> tests = args.length == 0
                ? TestCase.ALL.values()
                : List.of(args).stream().map(TestCase::byName).toList();
        runAll(tests);
    }

    static void runAll(Collection<TestCase> tests) {
        int failures = 0;
        for (TestCase test : tests) {
            failures += run(test);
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
        System.out.printf("%-10s %18s %18s%n", "Parametro", "Esperado", "Obtenido");

        int failures = 0;
        for (Map.Entry<String, Double> result : results.entrySet()) {
            Double expected = test.expected().get(result.getKey());
            String shown = "n/a";
            if (expected != null) {
                boolean ok = matches(expected, result.getValue());
                shown = format(expected);
                failures += ok ? 0 : 1;
            }
            System.out.printf("%-10s %18s %18s%n",
                    result.getKey(), shown, format(result.getValue()));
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
