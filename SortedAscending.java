import java.util.*;
public class SortedAscending {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter array elements");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        boolean isSorted=true;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]<nums[i-1])
            {
                isSorted=false;
                break;

            }
            
        }
        if(isSorted)
        {
            System.out.println("Yes , Sorted in Ascending order");
        }
        else{
            System.out.println("Not Sorted ");
        }
    }
    
}
