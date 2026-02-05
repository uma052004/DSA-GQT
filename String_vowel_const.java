import java.util.*;
public class String_vowel_const {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String : ");
        String str1=sc.next();
        int vowel_count=0;
        int const_count=0;
        String str=str1.toLowerCase();
        for(int i=0;i<str.length();i++)
        {
            if( str.charAt(i)>='a' && str.charAt(i)<='z')
            {
                if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u')
                {
                    vowel_count++;
                }
                else{
                    const_count++;
                }
            }
        }
        System.err.println("The vowel count is :"+vowel_count);
        System.err.println("The consonent count is :"+const_count);

    }
}
