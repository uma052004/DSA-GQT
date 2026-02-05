import java.util.*;
public class StringTotalCapitalandLowerCase {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String : ");
        String str1=sc.next();
        int capital_vowels=0;
        int lower_vowels=0;
        for(int i=0;i<str1.length();i++)
        {
             
                if(str1.charAt(i)=='A' || str1.charAt(i)=='E' || str1.charAt(i)=='I' || str1.charAt(i)=='O' || str1.charAt(i)=='U')
                {
                    capital_vowels++;
                }
                else if(str1.charAt(i)=='a' || str1.charAt(i)=='e' || str1.charAt(i)=='i' || str1.charAt(i)=='o' || str1.charAt(i)=='u')
                {
                    lower_vowels++;
                }
        }
        System.out.println("Capital vowels: "+capital_vowels);
        System.out.println("Lower vowels: "+lower_vowels);

    }
}
