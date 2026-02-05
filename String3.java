
    public class String3 {
    public static void main(String args[])
    {
        String str1="RAMA";
        String str2="SITA";
        String str3="RAMA";
        String str4="rama";

        if(str1.equalsIgnoreCase(str2)==true)
        {
            System.out.println("They are equal");
        }
         else
        {
            System.out.println("They are not equal");
        }
         if(str1.equalsIgnoreCase(str3)==true)
        {
            System.out.println("They are equal");
        }
         else
        {
            System.out.println("They are not equal");
        }
         if(str1.equalsIgnoreCase(str4)==true)
        {
            System.out.println("They are equal");
        }
        else
        {
            System.out.println("They are not equal");
        }
    }
}


