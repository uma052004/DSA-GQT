import java.util.*;
public class Collectionclass1 {
    public static void main(String args[])
    {
        ArrayList<Integer> aList =new ArrayList<>();
        aList.add(100);
        aList.add(50);
        aList.add(150);
        aList.add(25);
        aList.add(75);
        aList.add(15);
        aList.add(150);
        System.out.println(aList);

        // TreeSet
        TreeSet<Integer> treeset =new TreeSet<>();
        treeset.addAll(aList);
        System.out.println(treeset);

        //sort

        Collections.sort(aList);
        System.err.println(aList);

        //ArrayDeque

        ArrayDeque<Integer>  ad=new ArrayDeque<>();
        ad.add(10);
        ad.add(5);
        ad.add(30);
        ad.add(20);
        ad.add(15);
        ad.add(35);
        ad.add(25);
        // Collections.sort(ad);
        ArrayList<Integer> ls=new ArrayList<>();
        ls.addAll(ad);
        Collections.sort(ls);
        ad.clear();
        ad.addAll(ls);
        System.out.println(ad);
        


    }
}
