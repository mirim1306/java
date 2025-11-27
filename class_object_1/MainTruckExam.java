package class_object_1;

class Car2{
	String carname;
	String color;
	int velocity;
	void speedUp() {
		velocity+=5;
		System.out.println("속도 "+velocity+" 증가");
	}
	void speedDown() {
		velocity-=5;
		System.out.println("속도 "+velocity+" 감소");
	}
}

class Truck2 extends Car2{
	int ton=5;
//	void speedUp() {
//		velocity+=10;
//		System.out.println("속도 "+velocity+" 증가");
//	}
}

public class MainTruckExam {
	public static void main(String args[]) {
		Truck2 mytruck=new Truck2();
		mytruck.speedUp();
		mytruck.speedDown();
	}
}
