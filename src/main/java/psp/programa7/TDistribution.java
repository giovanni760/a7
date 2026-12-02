package psp.programa7;

/** Distribución t de Student calculada por integración numérica (regla de Simpson). */
public final class TDistribution {
    private static final double TOLERANCE = 1e-13;
    private static final int MAX_SEGMENTS = 1 << 20;

    private final int dof;
    private final double coefficient;

    public TDistribution(int dof) {
        if (dof < 1) {
            throw new IllegalArgumentException("Los grados de libertad deben ser al menos 1.");
        }
        this.dof = dof;
        this.coefficient = gammaRatio(dof) / Math.sqrt(dof * Math.PI);
    }

    /** Gamma((dof + 1) / 2) / Gamma(dof / 2). */
    private static double gammaRatio(int dof) {
        // Valor base para dof = 1 (impar) o dof = 2 (par); después se avanza de 2 en 2.
        boolean odd = dof % 2 == 1;
        double ratio = odd ? 1.0 / Math.sqrt(Math.PI) : Math.sqrt(Math.PI) / 2.0;
        for (int d = odd ? 1 : 2; d < dof; d += 2) {
            ratio *= (d + 1.0) / d;
        }
        return ratio;
    }

    private double density(double u) {
        return coefficient * Math.pow(1.0 + u * u / dof, -(dof + 1) / 2.0);
    }

    /** Área bajo la curva de 0 a x; se duplican los segmentos hasta converger. */
    public double integral(double x) {
        double previous = simpson(x, 10);
        for (int segments = 20; segments <= MAX_SEGMENTS; segments *= 2) {
            double current = simpson(x, segments);
            if (Math.abs(current - previous) < TOLERANCE) {
                return current;
            }
            previous = current;
        }
        return previous;
    }

    private double simpson(double x, int segments) {
        double width = x / segments;
        double sum = density(0.0) + density(x);
        for (int i = 1; i < segments; i++) {
            sum += (i % 2 == 1 ? 4.0 : 2.0) * density(i * width);
        }
        return sum * width / 3.0;
    }

    /** Valor x tal que el área de 0 a x es p (búsqueda binaria). */
    public double inverse(double p) {
        if (!(p >= 0.0 && p < 0.5)) {
            throw new IllegalArgumentException("p debe estar en el intervalo [0, 0.5).");
        }
        double low = 0.0;
        double high = 1.0;
        while (integral(high) < p) {
            high *= 2.0;
        }
        for (int i = 0; i < 60; i++) {
            double middle = (low + high) / 2.0;
            if (integral(middle) < p) {
                low = middle;
            } else {
                high = middle;
            }
        }
        return (low + high) / 2.0;
    }
}
