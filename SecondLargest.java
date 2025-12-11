import java.util.*;
class SecondLargest
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements");
        int n=sc.nextInt();
        int nums[]=new int[n];
        System.out.println("Enter array elements");
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        int largest=nums[0];
        int seclargest=-1;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>largest)
            {
                seclargest=largest;
                largest=nums[i];
            }
            else if(nums[i]<largest && nums[i]>seclargest)
            {
                seclargest=nums[i];
            }
        }
      System.out.println(seclargest);
    }
}