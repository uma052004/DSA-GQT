import java.util.*;
public class Stringsquarevowel {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String : ");
        String str1=sc.next();
        int vowels=0;
        int cons=1;
        String str=str1.toLowerCase();
        for(int i=0;i<str1.length();i++)
        {
            if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u')
            {
                 vowels+=str.charAt(i)*str.charAt(i);
               
            }
            else{
                cons=cons*str.charAt(i);
            }
  
        }

        if(vowels==0)
        {
            System.out.println("vowels sum with zero value cannot find the divident");
        }
        else{
            int divident =cons/vowels*vowels;
            System.out.println("The squares of all the vowels in the given string :"+vowels);
            System.err.println("The product of all the consonants of the given string :"+cons);
            System.out.println("The divident is :"+divident);
        }
    }
}
