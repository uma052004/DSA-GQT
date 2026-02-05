import java.util.*;

class AlphaNumMainS {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX S ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    i == 0 ||                          // top
                    i == n / 2 ||                      // middle
                    i == n - 1 ||                      // bottom
                    (j == 0 && i < n / 2) ||            // left (top half)
                    (j == n - 1 && i > n / 2)           // right (bottom half)
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN S ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (i == 0 && j > 0 && j < n - 1) ||          // top curve
                    (i == n / 2 && j > 0 && j < n - 1) ||      // middle curve
                    (i == n - 1 && j > 0 && j < n - 1) ||      // bottom curve
                    (j == 0 && i > 0 && i < n / 2) ||          // left curve (top)
                    (j == n - 1 && i > n / 2 && i < n - 1)     // right curve (bottom)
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
