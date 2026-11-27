class Student2{
    String college="RCPCOEP";
    String name;
    int age;

    //parameterized constructor
    Student2(String name,int age){
        this.name=name;
        this.age=age;
    }

    // copy constructor
    Student2(Student2 s1){
        this.name=s1.name;

    }
}
public class copycontructor{
    public static void main(String[] args){
        Student2 s1=new Student2("Someshwar",18);
        Student2 s2=new Student2(s1);
        System.out.println(s2.name);
    }
}
