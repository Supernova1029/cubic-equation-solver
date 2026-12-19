import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CubicMethodsTest {

    /* Urutan akar tidak penting, jadi dibandingkan setelah diurutkan */
    private static void assertRoots(String[] actual, String... expected) {
        String[] a = actual.clone(), e = expected.clone();
        Arrays.sort(a);
        Arrays.sort(e);
        assertArrayEquals(e, a, "roots were " + Arrays.toString(actual));
    }

    // D < 0: tiga akar real yang berbeda

    @Test
    void threeDifferentRealRoots() {
        // (x - 1)(x - 2)(x - 3)
        assertRoots(CubicMethods.solveForX(1, -6, 11, -6), "1", "2", "3");
    }

    @Test
    void readmeExample() {
        // x(x - 2)(x - 0.5)
        assertRoots(CubicMethods.solveForX(1, -2.5, 1, 0), "0", "0.5", "2");
    }

    @Test
    void negativeLeadingCoefficient() {
        // -2(x + 1)(x - 1)(x - 4)
        assertRoots(CubicMethods.solveForX(-2, 8, 2, -8), "-1", "1", "4");
    }

    // D > 0: satu akar real dan dua akar kompleks

    @Test
    void oneRealRootAndTwoComplexRoots() {
        // x^3 - 1
        assertRoots(CubicMethods.solveForX(1, 0, 0, -1), "1", "-0.5 + 0.866i", "-0.5 - 0.866i");
    }

    @Test
    void complexRootsWithZeroRealPart() {
        // 2(x - 3)(x^2 + 1)
        assertRoots(CubicMethods.solveForX(2, -6, 2, -6), "3", "0 + 1i", "0 - 1i");
    }

    // D = 0: akar kembar

    @Test
    void doubleRoot() {
        // (x - 1)^2 (x + 2)
        assertRoots(CubicMethods.solveForX(1, 0, -3, 2), "-2", "1", "1 (akar ganda)");
    }

    @Test
    void tripleRoot() {
        // (x - 2)^3
        assertRoots(CubicMethods.solveForX(1, -6, 12, -8), "2", "2", "2 (akar rangkap tiga)");
    }

    @Test
    void tripleRootAtZero() {
        // x^3
        assertRoots(CubicMethods.solveForX(1, 0, 0, 0), "0", "0", "0 (akar rangkap tiga)");
    }

    // Akar ganda dengan koefisien desimal: galat pembulatan membuat D sedikit meleset dari nol

    @Test
    void doubleRootIsNotShownAsComplex() {
        // (x + 3)^2 (x + 2.6), dulu tertulis "-3 + 0i" dan "-3 - 0i"
        assertRoots(CubicMethods.solveForX(1, 8.6, 24.6, 23.4), "-2.6", "-3", "-3 (akar ganda)");
    }

    @Test
    void doubleRootIsLabelled() {
        // (x + 3)^2 (x + 2.7), dulu "-3" muncul dua kali tanpa tanda akar ganda
        assertRoots(CubicMethods.solveForX(1, 8.7, 25.2, 24.3), "-2.7", "-3", "-3 (akar ganda)");
    }

    // Tulisan fungsinya

    @Test
    void writesTheFunction() {
        assertEquals("x^3 - 2.5x^2 + x", CubicMethods.function(new double[]{1, -2.5, 1, 0}));
        assertEquals("-x^3 + 5", CubicMethods.function(new double[]{-1, 0, 0, 5}));
        assertEquals("2x^3 - 3x^2 - 1", CubicMethods.function(new double[]{2, -3, 0, -1}));
        assertEquals("0.3333x^3 + x - 1", CubicMethods.function(new double[]{1.0 / 3, 0, 1, -1}));
    }

    // Membaca koefisien yang diketik

    @Test
    void readsNumbers() {
        assertEquals(2.0, CubicMethods.parseCoefficient("2"));
        assertEquals(-2.5, CubicMethods.parseCoefficient(" -2.5 "));
        assertEquals(2.5, CubicMethods.parseCoefficient("2,5"));
        assertEquals(0.5, CubicMethods.parseCoefficient(".5"));
        assertEquals(1500.0, CubicMethods.parseCoefficient("1.5e3"));
        assertEquals(3.0, CubicMethods.parseCoefficient("+3"));
    }

    @Test
    void rejectsTextThatIsNotANumber() {
        assertNull(CubicMethods.parseCoefficient(""));
        assertNull(CubicMethods.parseCoefficient("abc"));
        assertNull(CubicMethods.parseCoefficient("1 2"));
        assertNull(CubicMethods.parseCoefficient("NaN"));
        assertNull(CubicMethods.parseCoefficient("Infinity"));
        assertNull(CubicMethods.parseCoefficient("2d"));
        assertNull(CubicMethods.parseCoefficient("1e999"));
    }
}
