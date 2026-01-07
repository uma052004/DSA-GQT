import java.util.*;
public class square4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value :");
        int n=sc.nextInt();
        int count=1;
        for(int i=1;i<=n;i++)
        {
            int c=i;
            for(int j=1;j<=n;j++)
            {
                
                System.out.print(c+" ");
                c=c+5;
            }
            System.out.println();
        }
    }
}
