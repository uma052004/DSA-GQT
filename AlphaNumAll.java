import java.util.*;

public class AlphaNumAll {

      public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value : ");
        int n = sc.nextInt();

        /* ================= NUMBERS 1–10 ================= */

        System.out.println("\nNUMBER 1");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j==n/2) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 2");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0||i==n/2||i==n-1||(j==n-1&&i<n/2)||(j==0&&i>n/2))
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 3");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0||i==n/2||i==n-1||j==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 4");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j==n-1||i==n/2||(j==0&&i<=n/2))
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 5");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0||i==n/2||i==n-1||(j==0&&i<n/2)||(j==n-1&&i>n/2))
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 6");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0||i==n/2||i==n-1||j==0||(j==n-1&&i>n/2))
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 7");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0||j==n-1||i+j==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 8");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0||i==n/2||i==n-1||j==0||j==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 9");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0||i==n/2||j==n-1||(j==0&&i<n/2))
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("\nNUMBER 10");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j==n/2) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.print("  ");
            for(int j=0;j<n;j++){
                if(i==0||i==n-1||j==0||j==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        /* ================= WORD: GQT ================= */

        System.out.println("\nGQT");

        for(int i=0;i<n;i++){
            // G
            for(int j=0;j<n;j++){
                if(i==0||i==n-1||j==0||(i==n/2&&j>=n/2)||(j==n-1&&i>n/2))
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.print("  ");

            // Q
            for(int j=0;j<n;j++){
               if (
                    (i == 0 && j > 0 && j < n - 2) ||         
                    (i == n - 2 && j > 0 && j < n - 2) ||      
                    (j == 0 && i > 0 && i < n - 2) ||          
                    (j == n - 2 && i > 0 && i < n - 2) ||      
                    (i == j && i >= n / 2)                    
                )
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.print("  ");

            // T
            for(int j=0;j<n;j++){
                if(i==0||j==n/2)
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        /* ================= WORD: UMA ================= */

        System.out.println("\nUMA");

        for(int i=0;i<n;i++){
            // U
            for(int j=0;j<n;j++){
                if((j==0||j==n-1)&&i<n-1||i==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.print("  ");

            // M
            for(int j=0;j<n;j++){
                if(j==0||j==n-1||(i==j&&i<=n/2)||(i+j==n-1&&i<=n/2))
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.print("  ");

            // A
            for(int j=0;j<n;j++){
                if(i==0||i==n/2||j==0||j==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}

