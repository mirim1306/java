import java.util.Scanner;
public class morning_class_12{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        String[] subj={"C언어", "자바"};
        String[] name=new String[2];
        int[][] cjava=new int[2][3];
        double[] su=new double[2];

        for(int i=0; i<2; i++){

            System.out.print("이름 : ");
            name[i]=sc.next();

            for(int j=0; j<2; j++)
            do{
                System.out.print(subj[j]+"점수 : ");
                cjava[i][j]=sc.nextInt();
            } while(!(cjava[i][j]>=0 && cjava[i][j]<=100));

                cjava[i][2]=cjava[i][0]+cjava[i][1];

            su[i]=(double)cjava[i][2]/2;

        System.out.println("ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ");
        }
        System.out.println("이름\t총합\t평균");
        for(int i = 0; i < 2; i++) System.out.println(name[i]+"\t"+cjava[i][2]+"\t"+su[i]);
    }
}