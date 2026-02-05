public class StringM1 {
    public static void main (String args[])
    {
        String name="SachinRameshTendulkar";
        System.out.println("--------------CharAt--------------");
        char res=name.charAt(0);
        System.err.println(res);
        System.out.println("--------------Contains--------------");
        boolean str=name.contains("Ramesh");
        System.out.println(str);
        boolean str1=name.startsWith("Sachin");
        System.out.println(str1);
        boolean str2=name.endsWith("Tendulkar");
        System.out.println(str2);
        boolean str3=name.isBlank();
        System.out.println(str3);
        boolean str4=name.isEmpty();
        System.out.println(str4);
        
    }
}
