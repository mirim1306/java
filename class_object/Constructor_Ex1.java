package class_object;

import java.util.Scanner;

class inSum{
	int one;
	int two;
	int three;
	int four;
	int sum;
    inSum(int one, int two) {
    	this.one=one;
    	this.two=two;
		sum=one+two;
	}
	inSum(int one, int two, int three) {
		this.one=one;
    	this.two=two;
    	this.three=three;
		sum=one+two+three;
	}
	inSum(int one, int two, int three, int four) {
		this.one=one;
    	this.two=two;
    	this.three=three;
    	this.four=four;
		sum=one+two+three+four;
	}
}

public class Constructor_Ex1 {
	public static void main(String args[]) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("첫번째 수 입력 : ");
			int a=sc.nextInt();
			
			System.out.print("두번째 수 입력 : ");
			int b=sc.nextInt();
			
			System.out.print("세번째 수 입력 : ");
			int c=sc.nextInt();
			
			System.out.print("네번째 수 입력 : ");
			int d=sc.nextInt();
			
			inSum num1=new inSum(a, b);
			inSum num2=new inSum(a, b, c);
			inSum num3=new inSum(a, b, c, d);
			
			System.out.println(num1.one+"과(와) "+num1.two+"의 합은 "+num1.sum+"입니다.");
			System.out.println(num2.one+"과(와) "+num2.two+"과(와) "+num2.three+"의 합은 "+num2.sum+"입니다.");
			System.out.println(num3.one+"과(와) "+num3.two+"과(와) "+num3.three+"과(와) "+num3.four+"의 합은 "+num3.sum+"입니다.");
		}
	}
}
