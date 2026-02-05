import java.util.*;

class AlphaNumMainW {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX W ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    j == 0 ||                     // left vertical
                    j == n - 1 ||                 // right vertical
                    (i == j && i >= n / 2) ||     // left inner diagonal
                    (i + j == n - 1 && i >= n / 2)// right inner diagonal
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN W ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (j == 0 && i < n - 1) ||                  // left curve
                    (j == n - 1 && i < n - 1) ||              // right curve
                    (i + j == n - 1 && i >= n / 2) ||         // right inner curve
                    (i == j && i >= n / 2)                    // left inner curve
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}
