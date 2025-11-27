package class_object;

import java.util.Scanner;

class Point{
	double x;
	double y;
	double xx;
	double yy;
	void into() {
		System.out.println("("+x+", "+y+")");
	}
	void num(double xx, double yy) {
        x+=xx;
        y+=yy;
	}
}

public class MakePoint {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Point XY=new Point();

        System.out.print("현재 x좌표 입력 : ");
        XY.x=sc.nextDouble();

        System.out.print("현재 y좌표 입력 : ");
        XY.y=sc.nextDouble();

        XY.into();

        System.out.print("x의 이동 거리 : ");
        double xx=sc.nextDouble();

        System.out.print("y의 이동 거리 : ");
        double yy=sc.nextDouble();

        XY.num(xx, yy);

        XY.into();

        sc.close();
	}
}
