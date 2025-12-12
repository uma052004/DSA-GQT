import java.util.*;
public class ThirdSmallest {
   public static void main(String args[])
   {
     Scanner sc=new Scanner (System.in);
     System.out.println("Enter number of elements : ");
     int n=sc.nextInt();
     int nums[]=new int[n];
     System.out.println("Enter Array Elements :");
     for(int i=0;i<nums.length;i++)
     {
        nums[i]=sc.nextInt();
     }
     if(n<3)
     {
        System.out.println("Array must have atleast 3 elements ");
     }
     Arrays.sort(nums);
     System.out.println("the Third Smallest number is :"+nums[2]);

   }
    
}
