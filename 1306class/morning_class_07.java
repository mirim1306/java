import java.util.Scanner;
public class morning_class_07{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("정수 입력 : ");
        int num;
        int su=1;

        do{
            num=sc.nextInt();
            if(num<3 && num%2==0)
                System.out.print("다시 입력 : "); break;
        }while(true);

        int[] print=new int[num];
        for(int i=0; i<print.length; i++){
            if(num%2==0)
                print[i]=su++;
            else if(num/2==i)
                print[i]=su--;
        }

        for(int i=0; i<print.length; i++)
            System.out.print(print[i]);
    }
}