import java.util.*;

public class Array2DMovie {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter number of languages count: ");
        int lang = sc.nextInt();

        System.out.print("Enter number of type count: ");
        int type = sc.nextInt();

        System.out.print("Enter movies count in each type (per language): ");
        int movie = sc.nextInt();

        // As per problem statement (fixed values)
        long investment = 700;   // 700 crores (2025-26 investment)
        long prevProfit = 300;   // 300 crores (2024-25 profit)

        long[][][] arr = new long[lang][type][movie];
        long[] lang_arr = new long[lang];

        // Input collections
        System.out.println("\nEnter collection made by each movie (in CRORES):");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("\nInside language no: " + (i + 1));
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println("  Inside type no: " + (j + 1));
                for (int k = 0; k < arr[i][j].length; k++) {
                    System.out.print("    Enter Movie " + (k + 1) + " collection: ");
                    arr[i][j][k] = sc.nextLong();
                }
            }
        }

        // Calculations + Output
        long overallTotal = 0;

        System.out.println("\n================================\n");

        for (int i = 0; i < arr.length; i++) {
            long langSum = 0;

            System.out.println("Language " + (i + 1) + ":");
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println("  Type " + (j + 1) + ":");
                for (int k = 0; k < arr[i][j].length; k++) {
                    System.out.println("    Movie " + (k + 1) + " collection = " + arr[i][j][k] );
                    langSum += arr[i][j][k];
                }
            }

            lang_arr[i] = langSum;      // store language total
            overallTotal += langSum;    // add to overall
            System.out.println("  >> Total for Language " + (i + 1) + " = " + langSum );
        }

        // Profit/Loss
        long profit = overallTotal - investment;

        System.out.println("========================================");
        System.out.println("Overall Total Collection (2025-26) = " + overallTotal );
        System.out.println("Investment (2025-26) = " + investment  );

        if (profit > 0) {
            System.out.println("PROFIT (2025-26) = " + profit );
        } else if (profit < 0) {
            System.out.println("LOSS (2025-26) = " + Math.abs(profit));
        } else {
            System.out.println("No Profit No Loss (2025-26) = 0");
        }

        // Compare with previous year
        System.out.println("\nPrevious Year Profit (2024-25) = " + prevProfit );
        if (profit > prevProfit) {
            System.out.println("Result: More profitable than previous year ");
        } else if (profit == prevProfit) {
            System.out.println("Result: Same profit as previous year ");
        } else {
            System.out.println("Result: Not more profitable than previous year ");
        }

        // Overall collections from each language
        System.out.println("\n--- Overall collections from each language ---");
        for (int i = 0; i < lang_arr.length; i++) {
            System.out.println("Language " + (i + 1) + " total = " + lang_arr[i] );
        }

        sc.close();
    }
}
