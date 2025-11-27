package class_object;

import java.util.Scanner;

class Triangle{
	int base;
	int height;
    double area(){
        return 0.5*base*height;
    }
}

public class Tri_Test {
	public static void main(String[] args) {
	try (Scanner sc = new Scanner(System.in)) {
		Triangle tri1=new Triangle();
		tri1.base=sc.nextInt();
		tri1.height=sc.nextInt();
		System.out.println(tri1.area());
	}
	}
}
