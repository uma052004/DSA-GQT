public class StringM3 {
    public static void main(String args[])
    {
          String str="SachinRameshTendulkar";
          Class class1=str.getClass();
          System.err.println("class1");

          int hash=str.hashCode();
          System.err.println("hash");

          int charindex=str.indexOf('a');
          System.out.println(charindex);

          int charindex1=str.indexOf('a', 5);
          System.out.println(charindex1);

          int last1=str.lastIndexOf('a');
          System.out.println(last1);
          
    }
}
