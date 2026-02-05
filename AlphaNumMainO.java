import java.util.*;

class AlphaNumMainO {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX O ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    i == 0 ||                // top
                    i == n - 1 ||            // bottom
                    j == 0 ||                // left
                    j == n - 1               // right
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN O ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (i == 0 && j != 0 && j != n - 1) ||      // top curve
                    (i == n - 1 && j != 0 && j != n - 1) ||  // bottom curve
                    (j == 0 && i != 0 && i != n - 1) ||      // left curve
                    (j == n - 1 && i != 0 && i != n - 1)     // right curve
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
