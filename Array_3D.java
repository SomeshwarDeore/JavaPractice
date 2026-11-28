public class Array_3D {
    public static void main(String[] args){
        int Array[][][]={
            {{1,2,3},{67,45,22}},
            {{40,78,10},{12,34,2,}}
        };

        for(int i=0;i<2;i++){
            System.out.println("Block number:"+i);
            for(int j=0;j<2;j++){
                for(int k=0;k<3;k++){
                    System.out.print(Array[i][j][k]);
                    System.out.print(" ");
                }
                System.out.println();
            }
        }
    }
}