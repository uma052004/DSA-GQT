import java.util.*;

class AlphaNumMainY {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX Y ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (i == j && i <= n / 2) ||              // left diagonal (top)
                    (i + j == n - 1 && i <= n / 2) ||      // right diagonal (top)
                    (j == n / 2 && i > n / 2)              // vertical stem
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN Y ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (i == j && i < n / 2) ||               // left curve
                    (i + j == n - 1 && i < n / 2) ||       // right curve
                    (j == n / 2 && i >= n / 2)             // stem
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

