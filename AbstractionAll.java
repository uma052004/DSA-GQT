import java.util.*;
abstract class Shape
{
    public double area;
    static Scanner sc=new Scanner(System.in);
    abstract void collect();
    abstract void calculate();
    void display()
    {
        System.err.println("The area is :"+area);
    }
}
class circle extends Shape
{
    private double r;
    private final double pi=3.14;
    void collect()
    {
        System.out.println("Enter radius:");
        r=sc.nextDouble();

    }
    void calculate()
    {
       area=pi*r*r;
    }
}

class square extends Shape{
    private double side;
    void collect()
    {
        System.err.println("Enter side of a square");
        side=sc.nextDouble();
    }
    void calculate()
    {
        area=side*side;
    }
}

class Rectangle extends Shape{
    private double l,b;
    void collect()
    {
        System.err.println("Enter length:");
        l=sc.nextInt();
        System.err.println("Enter breadth:");
        b=sc.nextInt();
    }
    void calculate()
    {
        area=l*b;
    }
}

class Geometry
{
    void useshape(Shape s)
    {
        s.collect();
        s.calculate();
        s.display();
    }
}
public class AbstractionAll {
    public static void main(String[] args) {
        circle c=new circle();
        square s=new square();
        Rectangle r=new Rectangle();
        Geometry g=new Geometry();
        g.useshape(c);
        g.useshape(s);
        g.useshape(r);
        


    }
}
