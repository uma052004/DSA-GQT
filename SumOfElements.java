import java.util.*;
class SumOfElements
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter an array:");5
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
        }
        System.out.print(sum);
        sc.close();
    }
}