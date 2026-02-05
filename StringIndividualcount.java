import java.util.*;
public class StringIndividualcount
 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String : ");
        String str1=sc.next();
        int capital_count=0;
        int a=0;
        int e=0;
        int i=0;
        int o=0;
        int u=0;
        for(int j=0;j<str1.length();j++)
        {
            if(str1.charAt(j)>='A' && str1.charAt(j)<='Z')
            {
                capital_count++;
            }
            if(str1.charAt(j)=='A' || str1.charAt(j)=='a') 
               a++;
            else if( str1.charAt(j)=='E' || str1.charAt(j)=='e' ) 
                e++;
            else if(str1.charAt(j)=='I' || str1.charAt(j)=='i') 
                i++;
            else if(str1.charAt(j)=='O' || str1.charAt(j)=='o' ) 
                o++;
            else if( str1.charAt(j)=='U' || str1.charAt(j)=='u') 
                u++;
            {

            }
        }
        System.out.println("Total Capital count:"+capital_count);
        System.out.println("A/a: "+a);
        System.out.println("E/e: "+e);
        System.out.println("I/i: "+i);
        System.out.println("O/o: "+o);
        System.out.println("U/u: "+u);

    }
}

