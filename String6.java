public class String6 {
    public static void main(String args[])
    {
        String str1=new String("RAMA");
        String str2=new String("SITA");
        String str3=new String("RAMA");
        String str4=new String ("rama");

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