import java.util.*;
public class SumOfDiagonals {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an square matrix (nXn) :");
        int n=sc.nextInt();
        int mat[][]=new int[n][n];
        System.out.println("Enter matrix elements :");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                mat[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==j)
                {
                    sum+=mat[i][j];
                }
            }
        }
        System.out.println("The diagonal sum :"+sum);
    }
}
