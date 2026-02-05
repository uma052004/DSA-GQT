import java.util.*;

class AlphaNumMainR {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX R ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    j == 0 ||                               // left vertical
                    i == 0 ||                               // top
                    i == n / 2 ||                           // middle
                    (j == n - 1 && i > 0 && i < n / 2) ||   // right (top half)
                    (i - j == n / 2)                        // diagonal leg
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN R ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (j == 0) ||                                          // left curve
                    (i == 0 && j != 0 && j != n - 1) ||                  // top curve
                    (i == n / 2 && j != 0 && j != n - 1) ||              // middle curve
                    (j == n - 1 && i > 0 && i < n / 2) ||                // right curve
                    (i - j == n / 2)                                     // diagonal leg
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

