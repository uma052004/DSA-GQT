import java.util.*;

public class Array2dJagged2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of colleges: ");
        int clg = sc.nextInt();

        String[][][] names = new String[clg][][];
        int[][][] marks = new int[clg][][];

        // Create jagged structure
        for (int i = 0; i < clg; i++) {
            System.out.print("Enter number of classes in college " + (i + 1) + ": ");
            int cls = sc.nextInt();

            names[i] = new String[cls][];
            marks[i] = new int[cls][];

            for (int j = 0; j < cls; j++) {
                System.out.print("Enter number of students in College " + (i + 1) + " Class " + (j + 1) + ": ");
                int stu = sc.nextInt();

                names[i][j] = new String[stu];
                marks[i][j] = new int[stu];
            }
        }

        // Input names + marks
        for (int i = 0; i < clg; i++) {
            System.out.println("\n--- College " + (i + 1) + " ---");
            for (int j = 0; j < names[i].length; j++) {
                System.out.println("  Class " + (j + 1) + ":");
                for (int k = 0; k < names[i][j].length; k++) {
                    System.out.print("    Enter Student " + (k + 1) + " name: ");
                    names[i][j][k] = sc.next();

                    System.out.print("    Enter " + names[i][j][k] + " marks: ");
                    marks[i][j][k] = sc.nextInt();
                }
            }
        }

        // Display
        System.out.println("\n=========== DISPLAY ===========\n");

        for (int i = 0; i < clg; i++) {
            System.out.println("College " + (i + 1) + ":");
            for (int j = 0; j < names[i].length; j++) {
                System.out.println("  Class " + (j + 1) + ":");
                for (int k = 0; k < names[i][j].length; k++) {
                    System.out.println("    Student " + (k + 1) + " = " + names[i][j][k]
                            + " | Marks = " + marks[i][j][k]);
                }
            }
            System.out.println();
        }

        sc.close();
    }
}

