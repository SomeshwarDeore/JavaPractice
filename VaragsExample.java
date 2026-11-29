public class VaragsExample{
    public static int Add(int... number){
        int sum=0;
        for(int n:number){
            sum+=n;
        }
        return sum;
    }
    public static void main(String[] args){
        System.out.println(Add(10,20));
        System.out.println(Add(86,45,33,22));
    }
}