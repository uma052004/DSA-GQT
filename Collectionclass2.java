import java.util.*;
public class Collectionclass2 {
    public static void main(String args[])
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(100);
        al.add(50);
        al.add(150);
        al.add(25);
        al.add(75);
        al.add(18);
        al.add(175);
        al.add(125);
        System.err.println(al);
        System.out.println("------------------");
        System.out.println("For Loop Implementation");
        for(int i=0;i<al.size();i++)
        {
            System.out.println(al.get(i));
        }
        System.out.println("-------------------");
        System.out.println("For Each Loop Implementation");
        for(int x:al)
        {
            System.out.println(x);
        }

        System.out.println("-----------------");
           b

    }
}
