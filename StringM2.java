public class StringM2 {
    public static void main(String args[])
    {
        String str="SachinRameshTendulkar";
        int len=str.length();
        System.out.println(len);
        String rep=str.replace('a', '@');
        System.out.println(rep);
        String str1="       SachinRameshTendulkar     ";
        String strip1=str1.strip();
        System.out.println(strip1);
        String trim1=str1.trim();
        System.out.println(trim1);
        String upper=str.toUpperCase();
        System.out.println(upper);
        String lower=str.toLowerCase();
        System.out.println(lower);
        

        
    }
}
