import java.util.Scanner;
public class morning_class_03{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("끝단 입력 : ");
        int su=sc.nextInt();
        int[] gob=new int[]{1,2,3,4,5,6,7,8,9};

        for(int i=2;i<=su;i++){
            int dan=i;
            System.out.println(dan+"단");
            for(int j=0;j<9;j++){
                System.out.println(dan+"*"+gob[j]+"="+dan*gob[j]);
            }
            System.out.println("\n");
        }
    }
}