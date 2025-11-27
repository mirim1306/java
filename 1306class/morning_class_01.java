import java.util.Scanner;
public class morning_class_01{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int[] a=new int[5];
        int[] b=new int[5];
        int[] c=new int[5];

        System.out.print("수 5개 입력 : ");
        for(int i=0;i<5;i++){
            a[i]=sc.nextInt();
        }
        System.out.print("수 5개 입력 : ");
        for(int i=0;i<5;i++){
            b[i]=sc.nextInt();
        }
        System.out.print("수 10개의 합 : ");
        for(int i=0;i<5;i++){
            c[i]=a[i]+b[i];
            System.out.print(c[i]+" ");
        }
    }
}