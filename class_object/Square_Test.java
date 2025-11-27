package class_object;

import java.util.Scanner;

class Square{
	int Transverse;
	int length;
	int circumference(){
		return (Transverse+length)*2;
	}
	int area(){
		return Transverse*length;
	}
}

public class Square_Test {
	public static void main(String[] args) {
	try (Scanner sc = new Scanner(System.in)) {
		Square a=new Square();
		
		a.Transverse=sc.nextInt();
		a.length=sc.nextInt();
		
		System.out.println(a.circumference());
		System.out.println(a.area());
	}
	}
}
