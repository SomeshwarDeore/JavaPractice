public class StaticExample {
    static String college="Rc. Patel";

    public static void Display(){
        System.out.println("College "+college);
    }
    public static void main(String[] args){
        System.out.println(StaticExample.college);
        StaticExample.Display();
    }
}
