import java.util.Scanner;

public class MatrixOperations{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int marks[][]=new int[3][3];

        for(int i=0;i<3;i++){
            System.out.println("Enter marks of Student "+(i+1));
            for(int j=0;j<3;j++){
                marks[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            System.out.println();
            int total=0;
            for(int j=0;j<3;j++){
                total+=marks[i][j];
            }
            System.out.println("Student "+(i+1)+" Total : "+total);
            System.out.println("Student "+(i+1)+" Average : "+(total/3));
            System.out.println((total)/3>35? "Result : PASS":"Result : FAIL");
           
        } 
        sc.close();
    }
}