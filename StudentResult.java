import java.util.Scanner;
class StudentResults{
    int math;
    int phy;
    int chem;
    
    StudentResults(int math,int chem,int phy){
        this.math=math;
        this.phy=phy;
        this.chem=chem;
    }

    public void Result(){
        float marks=(this.math+this.phy+this.phy)/3;
        if(marks>35){
            System.out.println("PASS");
        }
        else if(marks>100){
            System.out.println("invalid marks try again...");
        }
        else{
            System.out.println("FAIL try next time !");
        }
        System.out.println("Your marks is :"+marks);
    }
}
public class StudentResult{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter marks of math:");
        int math=sc.nextInt();

        System.out.println("Enter marks of chemistry:");
        int chem=sc.nextInt();

        System.out.println("Enter marks of physics:");
        int phy=sc.nextInt();

        StudentResults S1=new StudentResults(math,phy,chem);
        S1.Result();
        sc.close();
    }
}