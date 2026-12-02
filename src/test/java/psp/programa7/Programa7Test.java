package psp.programa7;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class Programa7Test {

    @ParameterizedTest
    @ValueSource(strings = {"datos/prueba1.txt", "datos/prueba2.txt"})
    void coincideConLaTabla2(String file) throws IOException {
        TestCase test = TestCase.read(Path.of(file));
        Map<String, Double> results = Regression.analyze(test.x(), test.y(), test.xk());

        assertEquals(9, test.expected().size());
        test.expected().forEach((name, expected) ->
                assertEquals(expected, results.get(name), Math.abs(expected) * 1e-5, name));
    }

    @Test
    void ejecutaLasCuatroPruebas() {
        assertDoesNotThrow(() -> Main.main(new String[] {
            "datos/prueba1.txt", "datos/prueba2.txt", "datos/prueba3.txt", "datos/prueba4.txt"}));
    }

    @Test
    void integraLaDistribucionT() {
        // Valores de tabla: gl = 9, 10 y 1.
        assertEquals(0.35006, new TDistribution(9).integral(1.1), 1e-5);
        assertEquals(0.36757, new TDistribution(10).integral(1.1812), 1e-5);
        assertEquals(0.25, new TDistribution(1).integral(1.0), 1e-9);
        assertEquals(1.0, new TDistribution(1).inverse(0.25), 1e-9);
        assertEquals(1.96261, new TDistribution(1).inverse(0.35), 1e-5);
    }

    @Test
    void correlacionPerfecta() {
        Map<String, Double> results =
                Regression.analyze(new double[] {1, 2, 3}, new double[] {3, 5, 7}, 4);
        assertEquals(0.0, results.get("tailArea"));
        assertEquals(9.0, results.get("yk"), 1e-12);
    }

    @Test
    void rechazaDatosInvalidos() {
        double[] ok = {1, 2, 3};
        double[] flat = {2, 2, 2};
        double[] shortData = {1, 2};
        assertThrows(IllegalArgumentException.class, () -> Regression.analyze(ok, shortData, 1));
        assertThrows(IllegalArgumentException.class, () -> Regression.analyze(shortData, shortData, 1));
        assertThrows(IllegalArgumentException.class, () -> Regression.analyze(flat, ok, 1));
        assertThrows(IllegalArgumentException.class, () -> Regression.analyze(ok, flat, 1));
        assertThrows(IllegalArgumentException.class, () -> new TDistribution(0));
        assertThrows(IllegalArgumentException.class, () -> new TDistribution(3).inverse(-0.1));
        assertThrows(IllegalArgumentException.class, () -> new TDistribution(3).inverse(0.5));
        assertThrows(IllegalArgumentException.class, () -> Main.main(new String[0]));
    }

    @Test
    void fallaSiUnValorNoCoincide(@TempDir Path dir) throws IOException {
        Path file = Files.writeString(dir.resolve("mal.txt"), "xk=4\n1|3\n2|5\n3|8\nyk=999\n");
        assertThrows(IllegalStateException.class, () -> Main.main(new String[] {file.toString()}));
    }

    @Test
    void exigeElEstimado(@TempDir Path dir) throws IOException {
        Path file = Files.writeString(dir.resolve("sin-xk.txt"), "1|3\n2|5\n3|8\n");
        assertThrows(IllegalArgumentException.class, () -> TestCase.read(file));
    }
}
