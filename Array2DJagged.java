import java.util.*;
public class Array2DJagged {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num of clssrms: ");
        int cls=sc.nextInt();
       
         String arr[][]= new  String[cls][];
         for(int i=0;i<cls;i++)
         {
            System.out.println("ENter number of students in clss "+(i+1));
            int stu=sc.nextInt();
            arr[i]=new String[stu];
           
         }
         for(int i=0;i<arr.length;i++)
         {
            System.out.println("The clssroom num is :"+(i+1));
            for(int j=0;j<arr[i].length;j++)
            {
                System.err.println("Enter the student name :"+(j+1));
                arr[i][j]=sc.next();
            }
         }
         System.out.println("Displaying the student details inside the clssroom :");
          for(int i=0;i<arr.length;i++)
         {
            System.out.println("The clssroom num is :"+(i+1));
            for(int j=0;j<arr[i].length;j++)
            {
                System.err.println(" the student name :"+(j+1)+" is"+arr[i][j]);
               
            }
         }
    }
}
