class Dog2
{
    private String name;
    private String color;
    private String breed;
    private int age;
    private int cost;

    void SetData2(String name, String color, String breed , int age, int cost)
    {
        name=name;
        color=color;
        breed=breed;
        age=age;
        cost=cost;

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
public class EncapulationGSGG1 {
    public static void main(String args[])
    {
        Dog2 dog=new Dog2();
        dog.getData();
        System.out.println("-------------------");
        dog.SetData2("Rocky","Blue","pug",3,8000);
        dog.getData();


    }
}
