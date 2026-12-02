package psp.programa7;

import java.util.Map;

/** Un caso de prueba: pares (x, y), el estimado xk y los valores esperados (puede estar vacio). */
public record TestCase(String title, double[] x, double[] y, double xk, Map<String, Double> expected) {

    private static final double[] PROXY_ESTIMADO =
            {130, 650, 99, 150, 128, 302, 95, 945, 368, 961};

    public static final TestCase TEST1 = new TestCase(
            "TEST 1: tamano proxy estimado vs tamano real (Tabla 1)",
            PROXY_ESTIMADO,
            new double[] {186, 699, 132, 272, 291, 331, 199, 1890, 788, 1601},
            386,
            Map.of("r", 0.954496574, "r2", 0.91106371, "tailArea", 1.77517E-05,
                    "beta0", -22.55253275, "beta1", 1.727932426, "yk", 644.4293838,
                    "range", 230.0017197, "UPI", 874.4311035, "LPI", 414.427664));

    public static final TestCase TEST2 = new TestCase(
            "TEST 2: tamano proxy estimado vs horas reales (Tabla 1)",
            PROXY_ESTIMADO,
            new double[] {15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2},
            386,
            Map.of("r", 0.933306898, "r2", 0.871061766, "tailArea", 7.98203E-05,
                    "beta0", -4.038881575, "beta1", 0.16812665, "yk", 60.85800528,
                    "range", 27.55764748, "UPI", 88.41565276, "LPI", 33.3003578));

    public static final TestCase TEST3 = new TestCase(
            "TEST 3: tamano, programas 3-6",
            new double[] {100, 200, 300, 400},
            new double[] {115, 220, 285, 365},
            95,
            Map.of());

    public static final TestCase TEST4 = new TestCase(
            "TEST 4: horas, programas 3-6",
            new double[] {100, 200, 300, 400},
            new double[] {1.0, 1.8, 2.5, 3.0},
            95,
            Map.of());

    /** Casos por nombre, en orden: test1, test2, test3, test4. */
    public static final Map<String, TestCase> ALL = new java.util.LinkedHashMap<>(Map.of());

    static {
        ALL.put("test1", TEST1);
        ALL.put("test2", TEST2);
        ALL.put("test3", TEST3);
        ALL.put("test4", TEST4);
    }

    public static TestCase byName(String name) {
        TestCase test = ALL.get(name.toLowerCase(java.util.Locale.ROOT));
        if (test == null) {
            throw new IllegalArgumentException(
                    "Prueba desconocida: " + name + ". Usa: " + String.join(", ", ALL.keySet()));
        }
        return test;
    }
}
