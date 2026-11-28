import java.util.Scanner;
public class Array{
    public static void main(String[] args){
        int [] Array=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter element of Array of size (5):");

        for(int i=0 ; i<Array.length;i++){
            Array[i]=sc.nextInt();
        }
        System.out.println();

        for(int i=0 ; i<Array.length;i++){
            System.out.println(Array[i]);
        }
        sc.close();
    }
}