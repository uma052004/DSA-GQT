import java.util.*;
class String181

{  
   /*  Char[] ArrayConversion(String s)
    {
        char[] convert(String s )
        {
            char arr[]=new char[s.length()];
            for(int i=0;i<s.length();i++)
            {
                arr[i]=s.charAt(i);
            }
            return arr;
        }
    }*/
    public static void main(String args[])
    {   
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String 1:");
        String str1=sc.next();
        System.out.println("Enter String 2:");
        String str2=sc.next();
        int arr1[]=new int[str1.length()];
        int arr2[]=new int[str2.length()];
        if(str1.length()==str2.length())
        {
            
            char c1[]=str1.toCharArray();
            char c2[]=str2.toCharArray();
            Arrays.sort(c1);
            Arrays.sort(c2);
            for(int i=0;i<str1.length();i++)
            {
                if(arr1[i]!=arr2[i])
                {
                    System.out.println("The Strings are not Anagram");
                    System.exit(0);
                }
            }
           System.out.println("Strings are not Anagram");
        }
    }
}