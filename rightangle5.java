import java.util.Scanner;

public class rightangle5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value :");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
           
            for(int j=1;j<=i;j++)
            {
                if(i==1 || j==1 || i==n || j==i)
                {
                    System.err.print("$ ");
                }
                else{
                    System.err.print("# ");
                }
            }
            System.out.println();
        }
    }
}
