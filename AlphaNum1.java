import java.util.Scanner;

public class AlphaNum1 {
    public static void main(String args[])
    {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter  n value : ");
      int n=sc.nextInt();
      for(int i=0;i<n;i++)
      {
        for(int j=0;j<n;j++)
        {
            if((j==n/2))
            {
                System.out.print("* ");
            }
            else{
                System.out.print("  ");
            }
        }
        System.out.println();
      }
    }
}
