public class morning_class_02{
    public static void main(String args[]){
        int[] dan=new int[]{2,3,4,5,6,7,8,9};
        int[] gob=new int[]{1,2,3,4,5,6,7,8,9};
        for(int i=0;i<8;i++){
            System.out.println(dan[i]+"´Ü");
            for(int j=0;j<9;j++){
                System.out.println(dan[i]+"*"+gob[j]+"="+dan[i]*gob[j]);
            }
            System.out.println("\n");
        }
    }
}