package java_eclipse_1306;

//1306김태환
import java.util.Scanner;
public class Exam_1306{
  public static void main(String args[]){
      try (Scanner sc = new Scanner(System.in)) {
		System.out.print("학생수 입력 : ");
		  int in=sc.nextInt();

		  String[] subj={"중간", "기말"};
		  String[] name=new String[in];
		  int[][] score=new int[in][3];
		  double[] rp=new double[in];
		  int[] fod=new int[in];
		  
		  for(int i=0; i<in; i++){

		      System.out.print("이름 : ");
		      name[i]=sc.next();

		      for(int j=0; j<2; j++)
		      do{
		          System.out.print(subj[j]+"점수 : ");
		          score[i][j]=sc.nextInt();
		      } while(!(score[i][j]>=0 && score[i][j]<=100));

		      for(int j=0; j<2; j++)
		          score[i][2]+=score[i][j];

		      rp[i]=(double)score[i][2]/2;



		  System.out.println(" ");
		  }
		  for(int i=0; i<in; i++) fod[i]=1;
		  for(int i=0; i<in-1; i++){
		      for(int j=i+1; j<in; j++){
		          if(score[i][2]>score[j][2])
		              fod[j]++;
		          else if(score[i][2]<score[j][2])
		              fod[i]++;
		      }
		  }
		  System.out.println("이름\t\t중간\t기말\t평균\t석차\t12345678901234567890");
		  for(int i=0; i<in; i++){
		      System.out.print(name[i]+"\t\t"+score[i][0]+"\t"+score[i][1]+"\t"+rp[i]+"\t"+fod[i]+"\t");
		      for(int j=0; j<(int)rp[i]/5; j++)
		          System.out.print("*");
		      System.out.println(" ");
		  }
	}
  }
}
