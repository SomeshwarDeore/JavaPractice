class Methods{
    int math;
    int python;
    int age;
    String name;

    public int marks(int math,int python){
        return (math+python);
    }
    public float marks(float math){
        return ((math/60)*100);
    }
}
public class methodOverloading {
    public static void main(String[] args){
        Methods S1=new Methods();
        Methods S2=new Methods();
        System.out.println(S1.marks(55));
        System.out.println(S1.marks(100,40));
        System.out.println(S2.marks(40));
    }
}
