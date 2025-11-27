import java.util.Scanner;
public class morning_class_06{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("학생 수 입력 : ");
        int stu_num=sc.nextInt();
        int[] stu=new int[stu_num];
        int[] num=new int[stu_num];
        System.out.print("정수 입력 : ");
        for(int i=0;i<stu.length;i++){
            stu[i]=sc.nextInt();
            stu[i]*=3;
            if(stu[i]%2==0)
                stu[i]-=1;
            else
                stu[i]+=1;
            stu[i]=num[i];
        }
        System.out.print(num[stu_num]);
    }
}