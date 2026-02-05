public class String191 {
    public static void main(String args[])
    {
        
        String s1="Rama";
        System.out.println(s1);
        String s2="Sita";
        System.out.println(s2);
        s1.concat(s2);
        System.err.println("-----------------");
        System.out.println(s1);
        System.err.println("-----------------");
        s1=s1.concat(s2);
        System.out.println(s1);

    }
}
