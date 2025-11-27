package java_eclipse_1306;

//1306김태환
import java.util.Scanner;
public class MidNum_1306{
  public static void main(String args[]){
      try (Scanner sc = new Scanner(System.in)) {
		System.out.print("5개의 정수를 입력하세요. : ");
		  int[] num=new int[5];
		  
		  for(int i=0; i<5; i++)
		      num[i]=sc.nextInt();

		  System.out.print("입력데이타 : ");
		  for(int i=0; i<5; i++) System.out.print(num[i]+" ");
		  System.out.print("\n");

		  System.out.print("중간값 : ");
		  for(int i=0;i<num.length;i++)
		      for(int j=i+1;j<num.length;j++)
		          if(num[i]>num[j]){
		              int temp=num[i];
		              num[i]=num[j];
		              num[j]=temp;
		          }
		  System.out.print(num[2]);
	}
  }
}
