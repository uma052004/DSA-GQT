public class String7 {
    public static void main(String args[])
    {
        String str1="RAMA";
        String str2="SITA";
        String str3="RAMA";
        String str4="rama";
        String str5="Rama";

        if(str1.compareTo(str2)==0)
        {
            System.out.println("They are equal");
        }
         else
        {
            System.out.println("They are not equal");
        }
         if(str1.compareTo(str3)==0)
        {
            System.out.println("They are equal");
        }
         else
        {
            System.out.println("They are not equal");
        }
         if(str1.compareTo(str4)==0)
        {
            System.out.println("They are equal");
        }
        else
        {
            System.out.println("They are not equal");
        }
        if(str4.compareTo(str5)==0)
        {
            System.out.println("They are equal");
        }
        else{
            System.out.println("They are not equal");
        }
    }
}

