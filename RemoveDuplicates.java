import java.util.*;
public class RemoveDuplicates {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements ");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        int i=0;
        for(int j=1;j<nums.length;j++)
        {
            if(nums[j]!=nums[i])
            {
                nums[i+1]=nums[j];
                i++;
            }
        }
        System.out.println("After removing duplicates in array:");
        for(int k=0;k<=i;k++)
        {
            System.out.print(nums[k]+" ");
        }
    }
    
    
}
