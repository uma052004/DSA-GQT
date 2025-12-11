import java.util.*;
public class MaxElement 
{
    public static void main(String args[])
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of elements");
    int n=sc.nextInt();
    int nums[]=new int[n];
    for(int i=0;i<nums.length;i++)
    {
        nums[i]=sc.nextInt();
    }
    int max=nums[0];
    for(int i=0;i<nums.length;i++)
    {
        if(nums[i]>max)
        {
            max=nums[i];
        }
    }
    System.out.println(max);
    }
}
