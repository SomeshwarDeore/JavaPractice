import java.util.Scanner;
public class StudentArray {
    public static void main(String[] args){
        int marks[]=new int[6];
        Scanner sc=new Scanner(System.in);
        for(int i =0;i<6;i++){
            System.out.println("Enter element of Array index number :"+i);
            marks[i]=sc.nextInt();
        }
        sc.close();
        for(int i=0;i<6;i++){
            System.out.print(marks[i]);
            System.out.print(" ");
        }
        System.out.println();
    }
}