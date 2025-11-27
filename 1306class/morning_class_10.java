import java.util.*;
public class morning_class_10{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Á¤¼ö ÀÔ·Â : ");
        int su=sc.nextInt();
        int[] num=new int[su];
        int[] even=new int[su];
        int[] odd=new int[su];
        for(int i=0; i<num.length; i++){
            int random=(int)(Math.random()*9+1);
            num[i]=random;
        }
        for(int i=0; i<num.length; i++){
            System.out.print(num[i]+" ");
        }
        System.out.print("\n");
        for(int i=0; i<num.length; i++){
            if(num[i]%2==0)
                even[i]=num[i];
            else if(num[i]%2==1)
                odd[i]=num[i];
        }
        System.out.print("Â¦¼ö : ");
        for(int i=0; i<num.length; i++){
            if(even[i]==0){
                System.out.print(" ");
            }
            System.out.print(even[i]+" ");
        }
        System.out.print("\n");
        System.out.print("È¦¼ö : ");
        for(int i=0; i<num.length; i++){
            if(odd[i]==0){
                System.out.print(" ");
            }
            System.out.print(odd[i]+" ");
        }
    }
}