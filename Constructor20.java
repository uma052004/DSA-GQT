class Tiger
{
    private String name;
    private String color;
    private String country;
    private int age;

    public Tiger()
    {   
        super();
        this.name="Ramu";
        this.color="Yellow";
        this.country="Japan";
        this.age=7;

        System.err.println(name);
        System.err.println(color);
        System.err.println(country);
        System.err.println(age);
    }

    public Tiger(String name)
    {
        this();
        this.name=name;
        System.err.println(name);
        System.err.println(color);
        System.err.println(country);
        System.err.println(age);

    }

    public Tiger(String name , String color)
    {
        this("Bhageera");
        this.name=name;
        this.color=color;
        System.err.println(name);
        System.err.println(color);
        System.err.println(country);
        System.err.println(age);
    }

   public Tiger(String name , String color, String country)
   {
    this(" Sugreeva","Black");
    this.name=name;
    this.color=color;
    this.country=country;
    System.err.println(name);
    System.err.println(color);
    System.err.println(country);
    System.err.println(age);
   }
   public Tiger(String name , String color, String country,int age)
   {
    this(" Bharatha","white", "Korean");
    this.name=name;
    this.color=color;
    this.country=country;
    System.err.println(name);
    System.err.println(color);
    System.err.println(country);
    System.err.println(age);
   }


}
class Constructor20
{
    public static void main(String[] args) 
    {
        Tiger t1 =new Tiger("Laxman","orange","India",17);
    }
} 