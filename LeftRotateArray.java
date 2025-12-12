import java.util.*;

public class LeftRotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        int n = sc.nextInt();

        int nums[] = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("Enter number of left rotations:");
        int m = sc.nextInt();
        m = m % n;  // handle m > n

        // Store first m elements
        int temp[] = new int[m];
        for (int i = 0; i < m; i++) {
            temp[i] = nums[i];
        }

        // Shift remaining elements to the left
        for (int i = m; i < n; i++) {
            nums[i - m] = nums[i];
        }

        // Put temp elements at the end
        int index = n - m;
        for (int i = 0; i < m; i++) {
            nums[index + i] = temp[i];
        }

        // Print result
        System.out.println("Array after left rotation:");
        for (int x : nums) {
            System.out.print(x + " ");
        }
    }
}

