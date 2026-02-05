import java.util.*;

class AlphaNumMainN {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            /* ---------- BOX N ---------- */
            for (int j = 0; j < n; j++) {
                if (
                    j == 0 ||            // left vertical
                    j == n - 1 ||        // right vertical
                    i == j               // diagonal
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

