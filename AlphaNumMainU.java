import java.util.*;

class AlphaNumMainU {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX U ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (j == 0 && i != n - 1) ||          // left vertical
                    (j == n - 1 && i != n - 1) ||      // right vertical
                    (i == n - 1)                       // bottom bar
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN U ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (j == 0 && i > 0 && i < n - 1) ||          // left curve
                    (j == n - 1 && i > 0 && i < n - 1) ||      // right curve
                    (i == n - 1 && j > 0 && j < n - 1)         // bottom curve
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

