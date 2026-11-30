class Animal{
    public void bark(){
        System.out.println("Animal barks");
    }
}
class Dog extends Animal{
    public void eat(){
        System.out.println("Dog eats");
    }
}
class  Puppy extends Dog{
    public void weeping(){
        System.out.println("Puppy is weeping");
    }
}
public class MultilevelInheritance{
    public static void main(String[] args){
        Puppy P1=new Puppy();
        P1.bark();
        P1.eat();
        P1.weeping();
    }
}