class Dog3
{
    private String name;
    private String color;
    private String breed;
    private int age;
    private int cost;

    void setName(String name)
    {
        name=name;
    }
    void setColor(String name)
    {
        color=color;
    }
    void setBreed(String breed)
    {
        breed=breed;
    }
    void setage(int age)
    {
        age=age;
    }
    void setCost(int cost)
    {
        cost=cost;
    }

    String getname()
    {
        return name;
    }
    String getcolor()
    {
        return color;
    }
    String getbreed()
    {
        return breed;
    }
    int getage()
    {
        return age;
    }
    int getcost()
    {
        return cost;
    }

}
public class EncapsulationSSSG {
    public static void main(String args[])
    {
        Dog3 dog1=new Dog3();
        dog1.setName("Pandu");
        dog1.setColor("Balck");
        dog1.setBreed("Lab");
        System.out.println(dog1.getname());
        System.out.println(dog1.getcolor());
        System.out.println(dog1.getbreed());





    }
}

