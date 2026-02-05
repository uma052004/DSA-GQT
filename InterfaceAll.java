interface Calculator
{
    public static final int a=200;
    public abstract void add();
    default void sub()
    {
        System.err.println("Sub Method");
    }
    default  void Mul()
    {
        System.err.println("Mul Method");
    }
}
class ChildCalcy1 implements Calculator
{
    @Override
    public void add()
    {
        System.err.println("Add from ChildCalcy1");
    }
}
class ChildCalcy2 implements Calculator{
    @Override
    public void add()
    {
        System.err.println("Add from ChildCalcy2");
    }

}
class ChildCalcy3 implements Calculator{
    public void add()
    {
        System.out.println("Add from ChildCalcy3");
    }
}
class ChildCalcy4 implements Calculator{
    public void add()
    {
        System.err.println("Add from ChildCalcy4");
    }
}

interface Calculator1
{
    void sub();
    void add();
    void mul();
    void div();
}
interface Calculator2
{
    void add1();
    void sub1();
    void mul1();
    void div1();
}

class ChildCalcy5 implements Calculator1 , Calculator2{
     public void sub()
     {
        System.out.println("Hi From sub of Calculator1");
     }
    public void mul()
     {
        System.out.println("Hi From mul of Calculator1");
     }
    public void div()
     {
        System.out.println("Hi From div of Calculator1");
     }
    public void add()
     {
        System.out.println("Hi From add of Calculator1");
     }
      public void sub1()
     {
        System.out.println("Hi From sub1 of Calculator2");
     }
    public void mul1()
     {
        System.out.println("Hi From mul1 of Calculator1");
     }
       public void div1()
     {
        System.out.println("Hi From div of Calculator1");
     }
      public void add1()
     {
        System.out.println("Hi From add of Calculator1");
     }
}
interface Calculator3
{
    void add();
    void sub();
}
/*interface Calculator4 implements Calculator3
{
    void mul();
    void div();
} */
interface Calculator5 extends Calculator3{
    void add1();
    void sub1();
}
interface Calculator6{

}
class Calculator7
{

}
class Child extends Calculator7 implements Calculator6

{
    public void add()
    {
        System.err.println("Hi from add of calculator8 child");
    }
}
abstract class ChildCalcy6 implements Calculator3{
    public void add()
    {
        System.err.println("Hi From add of Calculator3 child");
    }
}
interface Calculator9
{
    public static final int a =200;
    public abstract void add1();
    public abstract void add2();
    public abstract void add3();
    public abstract void add4();
    default void sub1()
    {
        System.err.println(" Sub Method");
    }
    default void sub2()
    {
        System.err.println("Sub Method");
    }
    default void sub3()
    {
        System.err.println("Sub Method");
    }
    default void mul1()
    {
        System.err.println("Sub Method");
    }
    default void mul2()
    {
        System.err.println("Sub Method");
    }
    default void mul3()
    {
        System.err.println("Sub Method");
    }
}
@FunctionalInterface
interface Calculator10{
    void add();
  //  void add2();
   // void add3();
   default void sub1()
   {
    System.err.println("Sub Method");
   }
   default void sub2()
   {
    System.err.println("Sub Method");
   }
   default void sub3()
   {
    System.err.println("Sub Method");
   }
   default void mul1()
   {
    System.err.println("mul Method");
   }
   default void mul2()
   {
    System.err.println("mul Method");
   }
   default void mul3()
   {
    System.err.println("mul Method");
   }
}
public class InterfaceAll {
    public static void main(String[] args) {
        Calculator1 c;
        //Calculator1 c1=new Calculator1();
        Calculator1 c2=new Calculator1() {
            public void sub()
            {
                System.err.println("Hi Frpm sub of cal1");
            }
            public void mul()
            {
                System.err.println("Hi from mul of cal1");
            }
            public void div()
            {
                System.err.println("Hi from div of cal1");
            }
            public void add()
            {
                System.err.println("Hi from add of cal1");
            }
        };
        System.err.println(c2);
            
        
    }
}
