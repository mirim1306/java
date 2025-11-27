package class_object;

import java.util.Scanner;

class Mover{
	
	int cals(int su1) {
		return su1*su1;
	}
	int cals(int su1, int su2) {
		return su1*su2;
	}
	int cals(int su1, int su2, int su3) {
		return su1*su2*su3;
	}
}

public class Moverloading {
	public static void main(String args[]) {
		try (Scanner sc = new Scanner(System.in)) {
			Mover sum=new Mover();
			System.out.print("1.정사각형   *\n2.직사각형   *\n3.육면체     *\n입력선택 : ");
			int num=sc.nextInt();
			switch(num) {
				case 1 : System.out.print("정사각형의 한 변 입력 : "); int num1=sc.nextInt(); System.out.println("정사각형의 부피 : "+sum.cals(num1, num1));
				case 2 : System.out.print("직사각형의 두 변 입력 : "); int num2=sc.nextInt(); int num3=sc.nextInt(); System.out.println("직사각형의 부피 : "+sum.cals(num2, num3));
				case 3 : System.out.print("육면체의 세 변 입력 : "); int num4=sc.nextInt(); int num5=sc.nextInt(); int num6=sc.nextInt(); System.out.println("육면체의 부피 : "+sum.cals(num4, num5, num6));
			}
		}
	}
}
