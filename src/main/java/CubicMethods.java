import java.math.BigDecimal;
import java.math.RoundingMode;

public class CubicMethods {
    // Membulatkan ke 4 angka di belakang koma dan membuang nol yang tidak perlu (2.50 -> 2.5)
    private static String format(double value) {
        BigDecimal rounded = BigDecimal.valueOf(value).setScale(4, RoundingMode.HALF_UP);
        return rounded.signum() == 0 ? "0" : rounded.stripTrailingZeros().toPlainString();
    }

    /**
     * Membaca satu koefisien. Koma juga diterima sebagai tanda desimal (2,5 sama dengan 2.5).
     * Mengembalikan null kalau teksnya bukan angka, atau angkanya tak hingga.
     */
    public static Double parseCoefficient(String text) {
        String t = text.trim().replace(',', '.');
        // Double.parseDouble juga menerima "NaN", "Infinity" dan akhiran seperti "2d", jadi dicek dulu
        if (!t.matches("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?")) return null;
        double value = Double.parseDouble(t);
        return Double.isFinite(value) ? value : null;
    }

    public static String function(double[] coefficient) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < coefficient.length; i++) {
            double c = coefficient[i];
            int power = coefficient.length - i - 1;

            if (c == 0) continue;

            if (result.length() > 0) {
                result.append(c > 0 ? " + " : " - ");
            } else {
                if (c < 0) result.append("-");
            }

            double abs = Math.abs(c);
            String number = format(abs);
            if (power > 1) {
                if (abs == 1) result.append("x^").append(power);
                else result.append(number).append("x^").append(power);
            } else if (power == 1) {
                if (abs == 1) result.append("x");
                else result.append(number).append("x");
            } else {
                result.append(number);
            }
        } return result.length() == 0 ? "0" : result.toString();
    }

    public static String[] solveForX(double a, double b, double c, double d) {
        double p = -b / (3 * a);
        double q = Math.pow(p, 3) + (b * c - 3 * a * d) / (6 * a * a);
        double r = c / (3 * a);
        double q2 = Math.pow(q, 2);
        double s3 = Math.pow(r - p * p, 3);
        double D = q2 + s3;
        // Selisih yang sangat kecil hanya galat pembulatan double, jadi dianggap nol
        if (Math.abs(D) <= 1e-12 * Math.max(Math.max(q2, Math.abs(s3)), 1e-18 * Math.pow(p, 6))) D = 0;
        String[] akar = new String[3];

        if (D > 0) {
            double akarD = Math.sqrt(D);
            double u = Math.cbrt(q + akarD);
            double v = Math.cbrt(q - akarD);

            double x1 = u + v + p;
            double real = -(u + v) / 2 + p;
            double imajiner = (Math.sqrt(3) / 2) * (u - v);

            // Bagian imajiner yang hilang saat dibulatkan berarti akarnya sebenarnya akar ganda yang real,
            // misalnya (x + 3)^2 (x + 2.6), hanya saja D sedikit meleset dari nol karena galat pembulatan
            if (format(imajiner).equals("0")) return realRoots(x1, real, real);

            akar[0] = format(x1);
            akar[1] = format(real) + " + " + format(imajiner) + "i";
            akar[2] = format(real) + " - " + format(imajiner) + "i";
        }

        else if (D == 0) {
            double u = Math.cbrt(q);
            double x1 = 2 * u + p;
            double x2 = -u + p;
            return realRoots(x1, x2, x2);
        }

        else {
            // Dibatasi ke [-1, 1] supaya galat pembulatan tidak membuat acos menghasilkan NaN
            double cosSudut = Math.max(-1, Math.min(1, q / Math.sqrt(-Math.pow(r - p * p, 3))));
            double sudut = Math.acos(cosSudut);
            double t = 2 * Math.sqrt(-(r - p * p));

            double x1 = t * Math.cos(sudut / 3) + p;
            double x2 = t * Math.cos((sudut + 2 * Math.PI) / 3) + p;
            double x3 = t * Math.cos((sudut + 4 * Math.PI) / 3) + p;

            return realRoots(x1, x2, x3);
        }
        return akar;
    }

    // Tiga akar real. Akar yang sama setelah dibulatkan ditandai sebagai akar ganda atau rangkap tiga,
    // karena di dekat akar kembar galat pembulatan bisa membuat D tidak tepat nol
    private static String[] realRoots(double x1, double x2, double x3) {
        String[] s = {format(x1), format(x2), format(x3)};
        if (s[0].equals(s[1]) && s[1].equals(s[2])) {
            s[2] += " (akar rangkap tiga)";
            return s;
        }
        // Pindahkan pasangan yang sama ke posisi 2 dan 3
        if (s[0].equals(s[1])) s = new String[]{s[2], s[1], s[0]};
        else if (s[0].equals(s[2])) s = new String[]{s[1], s[0], s[2]};
        if (s[1].equals(s[2])) s[2] += " (akar ganda)";
        return s;
    }

    public static void printRoots(String[] akar) {
        System.out.println("\n=== HASIL AKAR ===");
        for (int i = 0; i < akar.length; i = i + 1) {
            System.out.println("Akar ke-" + (i + 1) + ": " + akar[i]);
        }
    }
}