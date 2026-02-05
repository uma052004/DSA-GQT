import java.util.Scanner;

public class String182 {
    public static void main(String args[])
    {
          
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String 1:");
        String str1=sc.next();
        String s1="";
        String s2="";
        String s3="";
        for(int i=0;i<str1.length();i++)
        {
            if(str1.charAt(i)>='A' && str1.charAt(i)<='Z')
            {
               s1+=str1.charAt(i);
            }
             if (str1.charAt(i)>=48 && str1.charAt(i)<=57)
            {
                s2+=str1.charAt(i);
            }
            else{
                s3+=str1.charAt(i);
            }
        }
        System.out.print(s1);
        System.err.println(s2);
        System.err.println(s3);
    }
}
