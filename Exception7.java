import java.util.*;
import java.util.InputMismatchException;

class Program1
{
    void function1() throws InputMismatchException,ArrayIndexOutOfBoundsException,ArithmeticException,NegativeArraySizeException{
        System.out.println("Function 1 Started");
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
        System.out.println("Function 1 Completed");
    }
}
class Program2
{
    void function2() throws Exception
    {   
        System.out.println("Function 2 started");
        Program1 p1 =new Program1();
        p1.function1();
        System.out.println("Function 2 completed");
    }
}
class Program3
{
    void function3()
    {
        try{
            System.out.println("Function 3 Started");
            Program2 p2=new Program2();
        }
        catch 
        {
                    
        }
        
    }
}
public class Exception7 {
    public static void main(String[] args) {
        
    }
}
