package java_eclipse_1306;

//1306김태환
import java.util.Scanner;
public class Accumulation_1306{
  public static void main(String args[]){
      try (Scanner sc = new Scanner(System.in)) {
		System.out.print("수 입력 : ");
		  int num=sc.nextInt();
		  int su1=1;
		  int su2=2;
		  do{
		      System.out.print(su1+"+"+su2+"=");
		      su1=su1+su2++;
		      System.out.print(su1+"\n");
		  }while(su2<=num);
	}
  }
}
