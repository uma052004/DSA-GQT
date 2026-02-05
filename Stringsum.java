import java.util.*;
public class Stringsum {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String : ");
        String str1=sc.next();
        int sum=0;
        for(int i=0;i<str1.length();i++)
        {
          sum+=str1.charAt(i);
        }
        System.out.println("The sum is :"+sum);

    }
}


