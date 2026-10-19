class SumOfElement{
    public static void main(){
        int sum=0;
        int [] marks={30,56,78,54,23};

        for(int i=0;i<marks.length;i++){
            sum+=marks[i];
        };

        System.out.println(sum);
    }
}