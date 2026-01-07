public class Wrapper1 {
    public static void main(String[] args) {
        System.out.println("Wrapper Classess");
        System.out.println("----------------");
        System.out.println("Byte Wrapper class");
        byte b=125;
        Byte b1=new Byte(b);
        System.out.println(b1.getClass());
        System.out.println("the value in byte:"+b1);
        System.out.println("Integer Wrapper class");
        int i=125654;
        Integer i1 =new Integer(i);
        System.out.println(i1.getClass());
        System.out.println("the value in Integer:"+i1);
        System.out.println("Short Wrapper class");
        short s=12525;
        Short s1=new Short(s);
        System.out.println(s1.getClass());
        System.out.println("the value in byte:"+s1);
        System.out.println("Character Wrapper class");
        Character c='A';
        Character c1=new Character(c);
        System.out.println(c1.getClass());
        System.out.println("the value in character:"+c1);
        System.out.println("String Wrapper class");
        String ss="UMA";
        String ss1=new String(ss);
        System.out.println(ss1.getClass());
        System.out.println("the value in byte:"+ss1);

    }
}
