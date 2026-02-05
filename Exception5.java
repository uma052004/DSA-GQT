import java.util.Scanner;

public class Exception5 {
    public static void main(String[] args) {
        try{
            Scanner sc=new Scanner(System.in);
        System.out.println("Enter a first number:");
        int num=sc.nextInt();
        System.out.println("Enter a Second number: ");
        int sec=sc.nextInt();
        int res=num/sec;
        System.out.println("The division operation is :"+res);
        System.out.println("Division operation Completed");
        System.out.println("Enter Size of an array:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter the pos:");
        int pos=sc.nextInt();
        System.out.println("Enter the value:");
        int val=sc.nextInt();
        arr[pos]=val;
        System.out.println("Array Operation Completed");
        }
        catch(ArithmeticException e)
        {
            System.out.println("Exception Handled "+e);
        }
        finally
        {
            System.out.println("Hello from Finally");
        }
    }
}
