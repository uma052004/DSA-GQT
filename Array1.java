import java.util.*;
public class Array1 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENter number of student :");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter student details :"+(i+1));
             arr[i]=sc.nextInt();
        }
         for (int i = 0; i < n; i++) {
            System.out.println("the student  "+(i+1)+" "+"is"+" "+(arr[i]));
             
        }
    }
}
