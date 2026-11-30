public class GetterSetter{
    private int age=18;
    String name;
    GetterSetter(String name){
        this.name=name;
    }
    //getter
    public int getter(){
        return age;
    }
    //setter
    public void setter(int age){
        this.age=age;
    }
    public static void main(String[] args){
        GetterSetter s1=new GetterSetter("Someshwar");
        System.out.println(s1.getter());
        s1.setter(20);
        System.out.println(s1.age);
    }
}
