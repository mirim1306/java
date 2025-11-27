package class_object_1;

abstract class Shape {
	public void draw() {
		System.out.println("도형 그리기");
	}
}
class Circle extends Shape{
	private String type="원";
	public void draw() {
		System.out.println(type+" 그리기");
	}
	public void painting() {
		System.out.println("색 칠하기");
	}
}

public class DrawingExam {
	public static void main() {
		Circle c=new Circle();
		c.draw();
		Shape s=c;
		s.draw();
		//s.painting();
//		Shape s1=new Shape();
	}
}
