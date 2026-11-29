class Students{
    String name;
    int age;
    String college="RCPCIEP";
    Students(int age,String name){
        this.age=age;
        this.name=name;
    }

    public void Display(){
        System.out.println(this.age);
        System.out.println(this.name);
        System.out.println(this.college);
    }
}
public class StudentDetails {
    public static void main(String[] args){
        Students s1=new Students(18,"Someshwar");
        s1.Display();
    }
}