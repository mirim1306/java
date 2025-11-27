package java_eclipse_1306;

//1306김태환
import java.util.Scanner;
public class Line_Triangle_1306{
  public static void main(String args[]){
      try (Scanner sc = new Scanner(System.in)) {
		System.out.print("행을 입력하세요. : ");
		  int line=sc.nextInt();
		  for(int i=line; i>=0; i--){
		      for(int j=i; j>=0; j--)
		          System.out.print(i*j);
		      System.out.println();
		  }
	}
  }
}
