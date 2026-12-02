package psp.programa7;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Un caso de prueba leído de un archivo de texto:
 * "xk=valor", pares "x|y", valores esperados opcionales "nombre=valor" y comentarios con #.
 */
public record TestCase(String title, double[] x, double[] y, double xk, Map<String, Double> expected) {

    public static TestCase read(Path file) throws IOException {
        String title = file.getFileName().toString();
        List<double[]> pairs = new ArrayList<>();
        Map<String, Double> values = new HashMap<>();
        for (String raw : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            String line = raw.trim();
            if (line.startsWith("# titulo:")) {
                title = line.substring("# titulo:".length()).trim();
            } else if (line.contains("|") && !line.startsWith("#")) {
                String[] parts = line.split("\\|");
                pairs.add(new double[] {Double.parseDouble(parts[0]), Double.parseDouble(parts[1])});
            } else if (line.contains("=") && !line.startsWith("#")) {
                String[] parts = line.split("=");
                values.put(parts[0].trim(), Double.parseDouble(parts[1].trim()));
            }
        }
        Double xk = values.remove("xk");
        if (xk == null) {
            throw new IllegalArgumentException("Falta la línea xk=valor en " + file);
        }
        double[] x = pairs.stream().mapToDouble(p -> p[0]).toArray();
        double[] y = pairs.stream().mapToDouble(p -> p[1]).toArray();
        return new TestCase(title, x, y, xk, values);
    }
}
