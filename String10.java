public class String10 {
    public static void main(String args[])
    {
        String str1=new String("RAMA");
        String str2=new String("SITA");
        String str3=new String("RAMA");
        String str4=new String ("rama");
        String  str5=new String("Rama");

        if(str1.compareToIgnoreCase(str2)==0)
        {
            System.out.println("They are equal");
        }
         else
        {
            System.out.println("They are not equal");
        }
         if(str1.compareToIgnoreCase(str3)==0)
        {
            System.out.println("They are equal");
        }
         else
        {
            System.out.println("They are not equal");
        }
         if(str1.compareToIgnoreCase(str4)==0)
        {
            System.out.println("They are equal");
        }
        else
        {
            System.out.println("They are not equal");
        }
        if(str4.compareToIgnoreCase(str5)==0)
        {
            System.out.println("They are equal");
        }
        else{
            System.out.println("They are not equal");
        }
    }
}

