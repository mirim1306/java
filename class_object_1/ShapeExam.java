package class_object_1;

public abstract class ShapeExam{
	public abstract double getArea();
	public abstract double getCircum();
}
class Circle1 extends ShapeExam {
    private int r;

    public Circle1(int r) {
        this.r = r;
    }
    public double getCircum() {
        return 2 * Math.PI * r;
    }
    public double getArea() {
        return r * r * Math.PI;
    }
}

class ShapeMainExam {
    public static void main(String[] args) {
        Circle1 circle = new Circle1(5); // 예시로 반지름을 5로 설정
        System.out.println("원의 둘레: " + circle.getCircum());
        System.out.println("원의 면적: " + circle.getArea());
    }
}
