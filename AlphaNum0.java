import java.util.Scanner;

public class AlphaNum0 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value : ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (
                    i == 0 ||                 // top bar
                    i == n - 1 ||             // bottom bar
                    j == 0 ||                 // left vertical
                    j == n - 1                // right vertical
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
