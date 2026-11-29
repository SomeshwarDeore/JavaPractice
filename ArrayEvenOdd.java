import java.util.Scanner;
public class ArrayEvenOdd{
    public static void main(String[] args){
        
        int Even=0;
        int odd=0;

        Scanner sc=new Scanner(System.in);
        int Array[]=new int[10];
        
        System.out.println("Enter Element of Array any 10 :");
        for(int i=0;i<10;i++){
            Array[i]=sc.nextInt();
        }
        sc.close();
        System.out.println();
        for(int i=0;i<Array.length;i++){
            if(Array[i]%2==0){
                Even++;
                System.out.println(Array[i]);
            }
        }
        System.out.println("Total number of Even number in Array is :"+Even);
        
        for(int i=0;i<Array.length;i++){
            if(Array[i]%2!=0){
                odd++;
                System.out.println(Array[i]);
            }
        }
        System.out.println("Total number of odd number in Array is :"+odd);
    }
}