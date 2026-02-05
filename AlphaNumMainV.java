import java.util.*;

class AlphaNumMainV {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX V ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (j == 0 && i < n - 1) ||          // left side
                    (j == n - 1 && i < n - 1) ||      // right side
                    (i == n - 1 && j == n / 2)        // bottom point
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN V ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (i == j && i <= n / 2) ||                     // left diagonal
                    (i + j == n - 1 && i <= n / 2)             // right diagonal
                                       // bottom join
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

