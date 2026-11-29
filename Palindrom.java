import java.util.Scanner;
public class Palindrom{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter any integer :");
        int num=sc.nextInt();
        int digit=0;
        int reverse=0;
        int n=num;

        while(num>0){
            digit=num%10;
            num=num/10;
            reverse=reverse*10+digit;

        }
        if(reverse==n){
            System.out.println("Palindrom");
        }
        else{
            System.out.println("Not palindrom");
        }
    }
}