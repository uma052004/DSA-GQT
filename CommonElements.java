import java.util.*;
public class CommonElements {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of an first array :");
        int n=sc.nextInt();
        int nums1[]=new int[n];
        System.out.println("Enter 1st array elements: ");
        for(int i=0;i<n;i++)
        {
            nums1[i]=sc.nextInt();
        }
        System.out.println("Enter size of an second array :");
        int m=sc.nextInt();
        int nums2[]=new int[m];
        System.out.println("Enter 2nd array elements: ");
        for(int i=0;i<m;i++)
        {
            nums2[i]=sc.nextInt();
        }
        System.out.println("Common Elements");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(nums1[i]==nums2[j])
                {
                    System.out.print(nums1[i]+" ");
                }
            }
        }
        
    }
}
