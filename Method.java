class Student{
    String name;
    int age;

    public void info(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
}
public class Method {
    public static void main(String[] args){
        Contructor s1=new Contructor();
        s1.name="Someshwar";
        s1.age=18;
        s1.info();
    }
}