import java.util.*;

class AlphaNumMainX {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX X ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    i == j ||                // left diagonal
                    i + j == n - 1            // right diagonal
                ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("    ");

            /* ---------- CURVED / OPEN X ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    (i == j && i != 0 && i != n - 1) ||          // inner left diagonal
                    (i + j == n - 1 && i != 0 && i != n - 1) ||  // inner right diagonal
                    (i == n / 2 && j == n / 2)                  // center join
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
