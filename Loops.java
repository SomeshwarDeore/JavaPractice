import java.util.Scanner;
public class Loops{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<=10;i++){
            System.out.println(i);
        }
        System.out.println("Enter any number");
        int number=sc.nextInt();
        int count=1;
        while(count<=10){
            System.out.println(number*count);
            count+=1;
        }
        int i=0;
        do{
            System.out.println("Someshwar");
            i+=1;
        }while(i<3);
    }
}