import java.util.*;
public class DoubleArray {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an array : ");
        int n=sc.nextInt();
        int res[]=new int[n*2];
        int arr[]=new int[n];
        System.out.println("Enter array elements:");
        for (int i= 0; i < n; i++) {
            arr[i]=sc.nextInt();
            
        }
       
        for(int i=0;i<n*2;i++)
            {
                res[i]=arr[i%n];
            }  
        
        System.out.println("The resultant is : ");
        for(int i=0;i<res.length;i++)
        {
            System.out.print(res[i]);
        }
        
    }
}
