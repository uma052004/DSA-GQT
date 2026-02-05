import java.util.*;
public class StringIdentitty {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int n=sc.nextInt();
        System.out.println("Enter number of columns: ");
        int m=sc.nextInt();
        System.out.println("Enter elements into matrix:");
        int arr[][]=new int[n][m];
         if(n!=m)
        {
         System.out.println("It is not Identity");
        }
        for (int i=0;i<n;i++) {
            for(int j=0;j<m;j++)
            {
                arr[i][j]=sc.nextInt();
            }
            
        }
       if(n!=m)
       
        if(m==n)
        {
           for (int i=0;i<n;i++) 
            {
            for(int j=0;j<m;j++)
            {
               if(i==j )
               {
                if(arr[i][j]!=1)
                {
                    System.out.println("It is not Identity matrix");
                    System.exit(0);
                }
               }

            }
            
           }
        }
        System.out.println("It is Identity matrix");
    }
}
