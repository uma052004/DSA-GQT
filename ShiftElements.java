import java.util.*;
public class ShiftElements {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of Elements:");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        System.out.println("Enter number of shifts:");
        int m=sc.nextInt();
        m=m%n;
        int temp[]=new int[m];
        for(int i=0;i<m;i++)
        {
           temp[i]=nums[n-m+i];
        }
        for(int i=n-1;i>=m;i--)
        {
            nums[i]=nums[i-m];
        }
        for(int i=0;i<m;i++)
        {
            nums[i]=temp[i];
        }
        System.out.println("After Shifting");
        for(int x=0;x<n;x++)
        {
            System.out.print(nums[x]+" ");
        }
    }
    
}
