import java.util.*;
public class StringPalindrome {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String :");
        String str1=sc.nextLine();
        String temp="";
        for(int i=str1.length()-1;i>=0;i--)
        {
            temp+=str1.charAt(i);
            
        }
        System.out.println("The reversed String is :"+temp);
            if(temp.equals(str1))
            {
                System.out.println("String is Palindrome ");
            }
            else{
                System.err.println("String is not Palindrome ");
            }
        
    }
}
