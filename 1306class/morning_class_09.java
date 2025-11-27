import java.util.Scanner;
public class morning_class_09{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("주민등록 번호 입력 : ");
        char[] id=new char[14];
        for(int i=0; i<14; i++){
            id[i]=sc.next().charAt(0);
            if(i>=8)
                id[i]='*';
        }
        System.out.print("주민등록 번호 : ");
        for(int i=0; i<14; i++)
            System.out.print(id[i]);
    }
}