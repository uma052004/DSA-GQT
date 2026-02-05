import java.util.*;
public class Stringreplacewithspecial {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a String ");
    String str1=sc.next();
    String result="";
      for(int i=0;i<str1.length();i++)
      {
        if(str1.charAt(i)=='A' || str1.charAt(i)=='E' || str1.charAt(i)=='I' || str1.charAt(i)=='O' || str1.charAt(i)=='U' ||
         str1.charAt(i)=='a' || str1.charAt(i)=='e' || str1.charAt(i)=='i' || str1.charAt(i)=='o' || str1.charAt(i)=='u'){
            result=result+'@';
        }
        else{
          result=result+str1.charAt(i);
        }
      }
      System.out.println("The replaced string is "+result);
    }

}
