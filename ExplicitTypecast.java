public class ExplicitTypecast {
    public static void main(String[] args) {
        long l=126;
        System.out.println("long value is :"+l);
        int i= (int)l;
        System.out.println("int value is :"+i);
        double d=(double)i;
        System.out.println("double value is :"+d);
        float f=(float)d;
        System.out.println("float value is :"+f);
        short s=(short)i;
        System.out.println("short value is :"+s);
        byte b= (byte)s;
        System.out.println("byte value is :"+b);
    }


}
