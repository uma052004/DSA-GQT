
import java.util.Scanner;

public class String183 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String: ");
        String str1=sc.nextLine();
        int arr[]= {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        String str=str1.toLowerCase();
        int temp=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)>='a' && str.charAt(i)<='z')
            {
                 temp=str.charAt(i)-'a';
                 arr[temp]=1;
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=1)
            {
                System.out.println("String is not Pangram");
                System.exit(0);
            }
        }
        System.out.println("String is Pangram");
    }
}
