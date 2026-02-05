import java.util.*;

class AlphaNumMainZ {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX Z ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    i == 0 ||              // top bar
                    i == n - 1 ||          // bottom bar
                    i + j == n - 1         // diagonal
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN Z ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (i == 0 && j > 0 && j < n - 1) ||      // top curve
                    (i == n - 1 && j > 0 && j < n - 1) ||  // bottom curve
                    (i + j == n - 1)                       // diagonal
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
