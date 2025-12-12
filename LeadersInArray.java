import java.util.*;
public class LeadersInArray {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of array elements :");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter Array Elements:");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        int maxright=Integer.MIN_VALUE;
        System.out.println("the Leaders:");
        for(int i=n-1;i>=0;i--)
        {
            if(nums[i]>maxright)
            {
                System.out.print(nums[i]+" ");
                maxright=nums[i];
            }
        }
    }
    
}
