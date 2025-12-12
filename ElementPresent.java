import java.util.*;
public class ElementPresent {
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
        System.out.println("Enter Search Element");
        int searchelement=sc.nextInt();
        boolean result=false;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==searchelement)
            {
                result=true;
                break;
            }
        }
        if(result)
        {
            System.out.println(searchelement+" is Present in an array");
        }
        else{
            System.out.println(searchelement+" is not Present in an array");
        }
    }
    
}
