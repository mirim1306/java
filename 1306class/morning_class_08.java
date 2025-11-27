import java.util.Scanner;
public class morning_class_08{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("치킨 주문 : ");
        String[] kfc=new String[3];
        kfc[0]="양념";
        kfc[1]="후라이드";
        kfc[2]="간장";
        String bamin=sc.next();
        for(int i=0; i<3; i++)
            if(kfc[i]==bamin) System.out.print(bamin+"치킨은 배달이 가능합니다.");
            else if(kfc[i]!=bamin) System.out.print(bamin+"치킨은 배달이 불가합니다.");
    }
}