class Dog4
{
    private String name;
    private String color;
    private String breed;
    private int age;
    private int cost;

    void SetData2(String name, String color, String breed , int age, int cost)
    {
        this.name=name;
        this.color=color;
        this.breed=breed;
        this.age=age;
        this.cost=cost;

    }
    void getData()
    {
        System.err.println(name);
        System.err.println(color);
        System.err.println(breed);
        System.err.println(age);
        System.err.println(cost);
    }

}
public class EncapsulationGSGS2 {
    public static void main(String args[])
    {
        Dog4 dog=new Dog4();
        dog.getData();
        System.out.println("-------------------");
        dog.SetData2("Rocky","Blue","pug",3,8000);
        dog.getData();


    }
}

