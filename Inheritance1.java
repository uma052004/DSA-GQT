class Animal
{
    String name;
    String color;
    String country;
    int age;
    public Animal()
    {
        name="Animal-1";
        color="Black-White";
        country="world";
        age=1;
    }

    public Animal(String name , String color, String country , int age)
    {
        this.name=name;
        this.color=color;
        this.country=country;
        this.age=age;
    }

    void display()
    {
        System.out.println(name);
        System.out.println(color);
        System.out.println(country);
        System.out.println(age);
    }
}

class Tiger extends Animal{
    public Tiger()
    {
        super();
    }
}

class Elephant extends Animal{
    public Elephant(){
         super("Jumbo","black","india",16);
    }
}
public class Inheritance1 {
    public static void main(String args[])
    {
       Tiger tiger =new Tiger();
       tiger.display();
       System.out.println("------------");
       Elephant elephant=new Elephant();
       elephant.display();
    }
}
