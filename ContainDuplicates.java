import java.util.*;
public class ContainDuplicates
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter Array elements:");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        boolean result=false;
        Arrays.sort(nums);
       for(int i=0;i<nums.length-1;i++)
       {
         if(nums[i]==nums[i+1])
         {
            result=true;
            break;
         }
       }
       if(result)
       {
        System.out.println("Duplicates Contains");
       }
       else{
        System.out.println("No Duplicates");
       }
    }
}
