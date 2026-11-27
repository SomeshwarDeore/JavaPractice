class Student1{
    String name;
    int age;
    
    Student1(String name,int age){
        this.name=name;
        this.age=age;
    }
    public void info(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
}
public class Contructor{
    public static void main(String[] args){
        Student1 s1=new Student1("Someshwar",18);
        s1.info();
    }
}
