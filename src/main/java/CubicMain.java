import java.util.Locale;
import java.util.Scanner;

public class CubicMain {

    private static void printTitle() {
        System.out.println("=== PROGRAM PENCARI AKAR KUBIK BERDASARKAN VANDERBILT ===");
    }

    public static void main(String[] args) {
        printTitle();
        double[] coefficient = new double[4];
        Scanner sc = new Scanner(System.in).useLocale(Locale.US); // desimal memakai titik, misalnya 2.5

        for (int i = 1; i < coefficient.length + 1; i++) {
            System.out.print("Masukan Koefisien ke-" + i + "= ");
            coefficient[i - 1] = sc.nextDouble();
        }

        if (coefficient[0] == 0) {
            System.out.println("\nKoefisien ke-1 tidak boleh 0, karena persamaannya bukan kubik.");
            return;
        }

        System.out.println("\n=== FUNGSI KUBIK ===");
        System.out.println(CubicMethods.function(coefficient));

        String[] hasil = CubicMethods.solveForX(coefficient[0], coefficient[1], coefficient[2], coefficient[3]);
        CubicMethods.printRoots(hasil);
    }
}
