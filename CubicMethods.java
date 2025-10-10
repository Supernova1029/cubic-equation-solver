public class CubicMethods {
    public static String function(double[] coefficient) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < coefficient.length; i++) {
            int c = (int) coefficient[i];
            int power = coefficient.length - i - 1;

            if (c == 0) continue;

            if (result.length() > 0) {
                result.append(c > 0 ? " + " : " - ");
            } else {
                if (c < 0) result.append("-");
            }

            int abs = Math.abs(c);
            if (power > 1) {
                if (abs == 1) result.append("x^").append(power);
                else result.append(abs).append("x^").append(power);
            } else if (power == 1) {
                if (abs == 1) result.append("x");
                else result.append(abs).append("x");
            } else {
                result.append(abs);
            }
        } return result.length() == 0 ? "0" : result.toString();
    }

    public static String[] Solve_For_X(double a, double b, double c, double d) {
        double p = -b / (3 * a);
        double q = Math.pow(p, 3) + (b * c - 3 * a * d) / (6 * a * a);
        double r = c / (3 * a);
        double D = Math.pow(q, 2) + Math.pow(r - p * p, 3);
        String[] akar = new String[3];

        if (D > 0) {
            double akarD = Math.sqrt(D);
            double u = Math.cbrt(q + akarD);
            double v = Math.cbrt(q - akarD);

            int x1 = (int) Math.round(u + v + p);
            int real = (int) Math.round(-(u + v) / 2 + p);
            int imajiner = (int) Math.round((Math.sqrt(3) / 2) * (u - v));

            akar[0] = "" + x1;
            akar[1] = real + " + " + imajiner + "i";
            akar[2] = real + " - " + imajiner + "i";
        }

        else if (D == 0) {
            double u = Math.cbrt(q);
            int x1 = (int)Math.round(2 * u + p);
            int x2 = (int)Math.round(-u + p);
            akar[0] = "" + x1;
            akar[1] = "" + x2;
            akar[2] = "Akar ganda real";
        }

        else {
            double sudut = Math.acos(q / Math.sqrt(-Math.pow(r - p * p, 3)));
            double t = 2 * Math.sqrt(-(r - p * p));

            int x1 = (int) Math.round(t * Math.cos(sudut / 3) + p);
            int x2 = (int) Math.round(t * Math.cos((sudut + 2 * Math.PI) / 3) + p);
            int x3 = (int) Math.round(t * Math.cos((sudut + 4 * Math.PI) / 3) + p);

            akar[0] = "" + x1;
            akar[1] = "" + x2;
            akar[2] = "" + x3;
        }
        return akar;
    }

    public static void Result(String[] akar) {
        System.out.println("\n=== HASIL AKAR ===");
        for (int i = 0; i < akar.length; i = i + 1) {
            System.out.println("Akar ke-" + (i + 1) + ": " + akar[i]);
        }
    }
}