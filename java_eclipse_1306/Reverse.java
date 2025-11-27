package java_eclipse_1306;

//1306김태환
import java.util.Scanner;
public class Reverse{
  public static void main(String[] args){
      try (Scanner sc = new Scanner(System.in)) {
		System.out.print("수 입력 : ");
		  int su=sc.nextInt();
		  int[] arr_su=new int[8];
		  int tmp=su;
		  
		  int i=0;
		  for(i=0; tmp!=0; i++){
		  	arr_su[i]=tmp%10;
		  	tmp=tmp/10;
		  }

		  System.out.print("결과 : ");
		  for(int j=0; j<i; j++)
		  	System.out.print(arr_su[j]);
	}
      System.out.println();
  }
}
