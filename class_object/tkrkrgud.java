package class_object;

import java.util.Scanner;

class Rectangle1 {
    private int width;
    private int height;

    Rectangle1() {
        this.width=1;
        this.height=1;
    }

    int calculatePerimeter() {
        return 2*(width+height);
    }

    int calculateArea() {
        return width*height;
    }

    int getWidth() {
        return width;
    }

    int getHeight() {
        return height;
    }

    void setWidth(int width) {
        if(width>0&&width<20) {
            this.width=width;
        }
        else {
            System.out.print("너무 값이 크거나 작습니다.");
        };
    }

    void setHeight(int height) {
        if(height>0&&height<20) {
            this.height=height;
        }
        else {
            System.out.print("너무 값이 크거나 작습니다.");
        }
    }
}
public class tkrkrgud {
    public static void main(String args[]) {
    	try (Scanner sc = new Scanner(System.in)) {
		}
    	Rectangle1 sum=new Rectangle1();
    	sum.setWidth(3);
    	sum.setHeight(5);
    	System.out.print("가로 : "+sum.getWidth()+", 세로 : "+sum.getHeight()+", 둘레 : "+sum.calculatePerimeter()+", 면적 : "+sum.calculateArea());
    }
}
