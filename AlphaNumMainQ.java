import java.util.*;

class AlphaNumMainQ {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value :");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

           

            System.out.print("    ");

            
            for (int j = 0; j < n; j++) {
                if (
                    (i == 0 && j > 0 && j < n - 2) ||          // top curve
                    (i == n - 2 && j > 0 && j < n - 2) ||      // bottom curve
                    (j == 0 && i > 0 && i < n - 2) ||          // left curve
                    (j == n - 2 && i > 0 && i < n - 2) ||      // right curve
                    (i == j && i >= n / 2)                    // tail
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

