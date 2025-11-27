package class_object;

import java.util.Scanner;

class Box{
	int width;
	int height;
	int depth;
	int volume() {
		return width*depth*height;
	}
}

public class TwoBox {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			Box a=new Box();
			
			System.out.print("가로 입력 : ");
			a.width=sc.nextInt();
			System.out.print("높이 입력 : ");
			a.height=sc.nextInt();
			System.out.print("세로 입력 : ");
			a.depth=sc.nextInt();
			System.out.print("부피 : ");
			System.out.println(a.volume());
			
			Box b=new Box();
			
			System.out.print("가로 입력 : ");
			b.width=sc.nextInt();
			System.out.print("높이 입력 : ");
			b.height=sc.nextInt();
			System.out.print("세로 입력 : ");
			b.depth=sc.nextInt();
			System.out.print("부피 : ");
			System.out.println(b.volume());
		}
	}
}
