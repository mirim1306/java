package class_object_1;

class Car1{
	Car1(){}
	Car1(String name){
		System.out.println("차 이름이 있는 생성자");
	}
}

public class Truck1 extends Car1 {
	Truck1(){
		super("강아지");
		System.out.println("Truck 생성자");
	}
	public static void main(String args[]) {
		@SuppressWarnings("unused")
		Truck1 mytruck=new Truck1();
	}
}
