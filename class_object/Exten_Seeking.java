package class_object;

import java.util.Scanner;

class Rectangle {
    protected double width;
    protected  double height;
    double getArea(){
        return width*height;
    }
}

public class Exten_Seeking {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
			Rectangle rect=new Rectangle();

			System.out.print("사각형의 밑변 입력 : ");
			rect.width=sc.nextDouble();

			System.out.print("사각형의 높이 입력 : ");
			rect.height=sc.nextDouble();

			System.out.println("사각형의 넓이 : "+rect.getArea());
		}
    }
}
