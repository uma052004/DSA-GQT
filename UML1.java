class Animal{
    void birth()
    {
        System.out.println(" Animal Gives birth");
    }
    void sound()
    {
        System.out.println(" Animal make sounds");
    }
    void sleep()
    {
        System.out.println("Animal  is sleeping");
    }
}

class Cat extends Animal{
    @Override
    void sound()
    {
        System.out.println(" make sound meow ");
    }

    void meow()
    {
        System.out.println("meow");
    }
}

class Dog extends Animal{
    @Override
    void sound()
    {
        System.out.println("make sound bow");
    }

    void bow()
    {
        System.out.println("Bow");
    }
}

class Elephant extends Animal{
    @Override
    void sound()
    {
        System.out.println(" make sound Gurr");
    }

    void gurr()
    {
        System.out.println(" Gurr");
    }
}
public class UML1 {
    public static void main(String args[])
    {
        System.out.println("---------------CAT---------------");
        Cat c=new Cat();
        c.birth();
        c.sound();
        c.sleep();
        c.meow();
        System.out.println("----------------DOG---------------");
        Dog d=new Dog();
        d.birth();
        d.sound();
        d.sleep();
        d.bow();
        System.out.println("----------------ELEPHANT---------------");
        Elephant ep=new Elephant();
        ep.birth();
        ep.sound();
        ep.sleep();
        ep.gurr();
    }
}
