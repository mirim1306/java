package class_object;

import java.util.Scanner;

public class Square_Test_01{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("가로 길이를 입력하세요: ");
        int width = scanner.nextInt();

        System.out.print("세로 길이를 입력하세요: ");
        int height = scanner.nextInt();

        Rectangle rectangle = new Rectangle(width, height);

        int area = rectangle.calculateArea();
        int perimeter = rectangle.calculatePerimeter();

        System.out.println("사각형의 넓이: " + area);
        System.out.println("사각형의 둘레: " + perimeter);

        scanner.close();
    }

    static class Rectangle {
        private int width;
        private int height;

        public Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }

        public int calculateArea() {
            return width * height;
        }

        public int calculatePerimeter() {
            return 2 * (width + height);
        }
    }
}
