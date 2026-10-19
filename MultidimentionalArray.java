class MultidimentionalArray{
    public static void main(String[] args){
        int [] [] [] Array={
            {{10,20,30},
            {40,50,60}},
            {{70,80,90},
            {100,110,120}}
        };

        System.out.println(Array[0][0][1]);
        System.out.println(Array[1][0][2]);
    }
}