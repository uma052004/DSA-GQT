  import java.util.*;
public class String185 {
   public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String : ");
        String str=sc.nextLine();
        int spc_count=0;
        int word_count=0;
        for(int i=0;i<str.length();i++)
        {
           if(str.charAt(i)==' ')
           {
            spc_count++;
           }
        }
      word_count=spc_count+1;
      String temp="";
      int count=0;
      System.out.println("The word count in the String is :"+word_count);
      String arr[]=new String[word_count];
      for(int i=str.length()-1;i>=0;i--)
      {
        if (str.charAt(i)==' '){
            arr[count++]=temp;
            
            temp="";
        }
        else{
              temp+=str.charAt(i);
        }
      }
      arr[count++]=temp;
      for(int i=0;i<word_count;i++)
      {
        System.out.print(arr[i]+" ");
      }
    }
}

