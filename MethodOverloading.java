

class Calculator
{
    int add(int a, int b )
    {
        return a+b;
    }
    float add(float a, float b )
    {
        return a+b;
    }
    double add(double a, double b )
    {
        return a+b;
    }
    float add(int a, float b )
    {
        return a+b;
    }
    float add(float a, int b )
    {
        return a+b;
    }
    double add(double a, int b )
    {
        return a+b;
    }
    double add(int a, double b )
    {
        return a+b;
    }
}
public class MethodOverloading {
    public static void main(String args[])
    {
       Calculator calc=new Calculator();
       int a=10,b=20;
       float m =23.5f, n=34.5f;
       double p=236.789,q=879.963;

       int res=calc.add(a,b);
       System.out.println(res);
       System.err.println("--------------");
       float res1=calc.add(m,n);
       System.out.println(res1);
       System.out.println("---------------");
       double res2=calc.add(p,q);
       System.err.println(res2);
       System.err.println("---------------");
       float res3=calc.add(m,a);
       System.err.println(res3);
       System.err.println("---------------");
       float res4=calc.add(b,n);
       System.err.println(res4);
       System.err.println("----------------");
       double res5=calc.add(a,p);
       System.err.println(res5);
       System.out.println("----------------");
       double res6=calc.add(q,b);
       System.err.println(res6);
       System.err.println("----------------");


    }
}
