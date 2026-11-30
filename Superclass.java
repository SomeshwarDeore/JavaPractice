class Super{
    String name="Someshwar";
    Super(){
        System.out.println("Hello from super");
    }
}
class Base extends Super{
    Base(){
        super();
        System.out.println("hello from base");
    }
}
public class Superclass {
    public static void main(String[] args){
        Base obj=new Base();
    }
}
