package class_object;

import java.util.Scanner;

class Point1{
	private int x;
	private int y;
	Point1(int x, int y){
		this.x=x;
		this.y=y;
	}
	int getX() {
		return this.x;
	}
	int getY() {
		return this.y;
	}
	double distance(Point1 p){
		return Math.sqrt(Math.pow((this.getX()-p.getX()),2)+Math.pow((this.getY()-p.getY()),2));
	}
}

public class Distance {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("첫번째 점의 좌표 입력 : ");
			Point1 p1=new Point1(sc.nextInt(),sc.nextInt());
			
			System.out.print("두번째 점의 좌표 입력 : ");
			Point1 p2=new Point1(sc.nextInt(),sc.nextInt());
			
			double dist=p1.distance(p2);
			System.out.println(dist);
			
			dist=p2.distance(p1);
			System.out.println(dist);
		}
	}
}
