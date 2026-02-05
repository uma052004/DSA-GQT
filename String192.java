public class String192 {
    public static void main(String args[])
    {
        StringBuffer sb=new StringBuffer("Rama");
        System.out.println(sb);
        StringBuffer sb1=new StringBuffer("Rama");
        System.out.println(sb1);
         System.err.println("-----------------");
        StringBuffer sb2=new StringBuffer("sita");
        sb.append(sb2);
        System.out.println(sb);
         System.err.println("-----------------");
        StringBuffer sb3=new StringBuffer("Sita");
        sb1.append(sb3);
        System.out.println(sb1);
    }
}