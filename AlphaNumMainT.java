import java.util.*;

class AlphaNumMainT {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX T ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    i == 0 ||                 // top bar
                    j == n / 2                // center vertical
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN T ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (i == 0 && j > 0 && j < n - 1) ||   // top curve
                    (j == n / 2)                        // vertical stem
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
