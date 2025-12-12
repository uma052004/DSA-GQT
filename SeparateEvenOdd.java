import java.util.*;
public class SeparateEvenOdd {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements :");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter Array elements");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        System.out.println("Even numbers:");
        
        for(int  x :nums)
        {
            if(x%2==0)
            {
                System.out.print(x+" ");
            }
        }
        System.out.println();
        System.out.println("Odd numbers:");
        for(int x: nums)
        {
            if(x%2!=0)
            {
                System.out.print(x+" ");
            }
        }
    }
    
}
