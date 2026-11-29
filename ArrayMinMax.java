import java.util.Scanner;
public class ArrayMinMax{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] Array=new int[6];
    
        System.out.println("Enter Element of Array :");
        for(int i=0;i<6;i++){
            Array[i]=sc.nextInt();
        }
        int min=Array[0];
        int max=Array[0];
        
        for(int i=0;i<6;i++){
            if(Array[i]>max){
                max=Array[i];
            }
            else{
                min=Array[i];
            }

        }
        System.out.println();
        System.out.println("Maximum number is:"+max);
        System.out.println("minimum number is :"+min);
    }
}