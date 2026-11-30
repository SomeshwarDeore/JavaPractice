class Animal{
    public void sound(){ 
        System.out.println("Animal barks");
    }
}
class dog extends Animal{
    @Override
    public void sound(){
        System.out.println("DOG barks");
    }
}
public class overriding {
    public static void main(String[] args){
        Animal D=new dog();
        D.sound();
    }
}