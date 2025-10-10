import java.util.Scanner;

public class CubicMain {

    public static void Tittle() {
        System.out.println("=== PROGRAM PENCARI AKAR KUBIK BERDASARKAN VANDERBILT ===");
    }

    public static void main(String[] args) {
        Tittle();
        double[] coefficient = new double[4];
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i < coefficient.length + 1; i++) {
            System.out.print("Masukan Koefisien ke-" + i + "= ");
            coefficient[i - 1] = sc.nextDouble();
        }

        System.out.println("\n=== FUNGSI KUBIK ===");
        System.out.println(CubicMethods.function(coefficient));

        String[] hasil = CubicMethods.Solve_For_X(coefficient[0], coefficient[1], coefficient[2], coefficient[3]);
        CubicMethods.Result(hasil);
    }
}
