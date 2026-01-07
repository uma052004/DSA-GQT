public class Wrapper2 {
    public static void main(String args[])
    {
        System.out.println("Wrapper classes for Float and Double");
        float f=123.4f;
        Float f1=new Float(f);
        System.out.println(f1.getClass());
        System.out.println("the float in wrppaer classes:"+f1);
        double d=123.45896d;
        Double d1=new Double(d);
        System.out.println(d1.getClass());
        System.out.println("the double in wrppaer classes:"+d1);

    }
}
