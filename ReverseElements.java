import java.util.*;
public class ReverseElements {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        int left=0;
        int right=nums.length-1;
        while(left<right)
        {
           int temp=nums[left];
           nums[left]=nums[right];
           nums[right]=temp;

           left++;
           right--;

        }

        System.out.println("Reversed array is "+Arrays.toString(nums));

    }
    
}
