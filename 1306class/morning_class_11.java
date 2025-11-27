import java.util.*;
public class morning_class_11{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("로또 번호 : ");
        int[] num=new int[6];
        int random;
        for(int i=0; i<num.length; i++){
            random=(int)(Math.random()*45+1);
            num[i]=random;
            for(int j=0; j<i; j++){
                if(num[i]==num[j]){
                    i--;
                    break;
                }
            }
        }

        for(int i=0; i<num.length; i++)
            for(int j=i+1; j<num.length; j++)
                if(num[i]>num[j]){
                    int temp=num[i];
                    num[i]=num[j];
                    num[j]=temp;
                }

        for(int i=0; i<num.length; i++){
            System.out.print(num[i]+" ");
        }
    }
}