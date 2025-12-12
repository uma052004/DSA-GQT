import java.util.*;
public class BubbleSort 
{
   public static void main(String args[])
   {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter number of elements");
      int n=sc.nextInt();
      int nums[]=new int[n];
      System.out.println("Enter Array elements");
      for(int i=0;i<nums.length;i++)
      {
        nums[i]=sc.nextInt();
      }
      for(int i=0;i<nums.length;i++)
      {
        int min=i;
        for(int j= i+1;j<nums.length;j++)
        {
            if(nums[j]<nums[min])
            {
               min=j;
            }
        }
        if(min!=i)
        {
           int temp=nums[i];
           nums[i]=nums[min];
           nums[min]=temp;
        }
      }
      System.out.println("Sorted Array :");
      for(int x=0;x<nums.length;x++)
      {
        System.out.print(nums[x]+" ");
      }
   }

    
}
