import java.util.Scanner;

public class CubicMain {

    private static void printTitle() {
        System.out.println("=== PROGRAM PENCARI AKAR KUBIK BERDASARKAN VANDERBILT ===");
    }

    public static void main(String[] args) {
        double[] coefficient;
        if (args.length == 4) {
            // Koefisien bisa langsung diberikan: java CubicMain 1 -6 11 -6
            coefficient = new double[4];
            for (int i = 0; i < 4; i++) {
                Double value = CubicMethods.parseCoefficient(args[i]);
                if (value == null) {
                    System.err.println("Koefisien ke-" + (i + 1) + " (\"" + args[i] + "\") bukan angka.");
                    System.exit(1);
                }
                coefficient[i] = value;
            }
            printTitle();
        } else if (args.length == 0) {
            printTitle();
            coefficient = askCoefficients(new Scanner(System.in));
            if (coefficient == null) return; // input habis sebelum keempat koefisien terisi
        } else {
            System.err.println("Cara pakai: java CubicMain [a b c d]");
            System.err.println("Tanpa argumen, keempat koefisien ditanyakan satu per satu.");
            System.exit(2);
            return;
        }

        if (coefficient[0] == 0) {
            System.out.println("\nKoefisien ke-1 tidak boleh 0, karena persamaannya bukan kubik.");
            if (args.length == 4) System.exit(1);
            return;
        }

        System.out.println("\n=== FUNGSI KUBIK ===");
        System.out.println(CubicMethods.function(coefficient));

        String[] hasil = CubicMethods.solveForX(coefficient[0], coefficient[1], coefficient[2], coefficient[3]);
        CubicMethods.printRoots(hasil);
    }

    // Menanyakan ulang kalau yang diketik bukan angka, supaya program tidak berhenti dengan error
    private static double[] askCoefficients(Scanner sc) {
        double[] coefficient = new double[4];
        for (int i = 0; i < coefficient.length; i++) {
            while (true) {
                System.out.print("Masukan Koefisien ke-" + (i + 1) + "= ");
                if (!sc.hasNextLine()) {
                    System.out.println();
                    return null;
                }
                String line = sc.nextLine();
                Double value = CubicMethods.parseCoefficient(line);
                if (value != null) {
                    coefficient[i] = value;
                    break;
                }
                if (line.isBlank()) System.out.println("Koefisien belum diisi.");
                else System.out.println("\"" + line.trim() + "\" bukan angka. Contoh: 2, -3 atau 2.5");
            }
        }
        return coefficient;
    }
}
