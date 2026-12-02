package psp.programa7;

import java.util.LinkedHashMap;
import java.util.Map;

/** Correlación, significancia, regresión lineal e intervalo de predicción al 70%. */
public final class Regression {
    private Regression() {
    }

    public static Map<String, Double> analyze(double[] x, double[] y, double xk) {
        if (x.length != y.length || x.length < 3) {
            throw new IllegalArgumentException("Se requieren al menos 3 pares (x, y).");
        }
        int n = x.length;
        double sumX = 0;
        double sumY = 0;
        for (int i = 0; i < n; i++) {
            sumX += x[i];
            sumY += y[i];
        }
        double avgX = sumX / n;
        double avgY = sumY / n;

        double sxx = 0;
        double syy = 0;
        double sxy = 0;
        for (int i = 0; i < n; i++) {
            sxx += (x[i] - avgX) * (x[i] - avgX);
            syy += (y[i] - avgY) * (y[i] - avgY);
            sxy += (x[i] - avgX) * (y[i] - avgY);
        }
        if (sxx == 0 || syy == 0) {
            throw new IllegalArgumentException("x e y no pueden ser constantes.");
        }

        double r = sxy / Math.sqrt(sxx * syy);
        double r2 = r * r;
        double beta1 = sxy / sxx;
        double beta0 = avgY - beta1 * avgX;
        double yk = beta0 + beta1 * xk;

        TDistribution t = new TDistribution(n - 2);
        // Con correlación perfecta el estadístico es infinito y no queda área en las colas.
        double tailArea = 0;
        if (r2 < 1) {
            double statistic = Math.abs(r) * Math.sqrt(n - 2) / Math.sqrt(1 - r2);
            tailArea = 1 - 2 * t.integral(statistic);
        }

        double squaredResiduals = 0;
        for (int i = 0; i < n; i++) {
            double residual = y[i] - beta0 - beta1 * x[i];
            squaredResiduals += residual * residual;
        }
        double sigma = Math.sqrt(squaredResiduals / (n - 2));
        double range = t.inverse(0.35) * sigma
                * Math.sqrt(1 + 1.0 / n + (xk - avgX) * (xk - avgX) / sxx);

        Map<String, Double> results = new LinkedHashMap<>();
        results.put("r", r);
        results.put("r2", r2);
        results.put("tailArea", tailArea);
        results.put("beta0", beta0);
        results.put("beta1", beta1);
        results.put("yk", yk);
        results.put("range", range);
        results.put("UPI", yk + range);
        results.put("LPI", yk - range);
        return results;
    }
}
