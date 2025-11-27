package class_object_1;

class Car3{
	String name="차";
	void print() {
		System.out.println("[나는 "+name+"이다.]");
	}
}
class Bus extends Car3{
	String name="버스";
	void print() {
		System.out.println("[차의 종류는 "+name+"이다.]");
	}
}
class Truck3 extends Car3{
	String name="트럭";
	void print() {
		System.out.println("[차의 종류는 "+name+"이다.]");
	}
	public static void main(String args[]) {
		Car3 mycar, yourcar;
		Bus mybus;
		Truck3 mytruck;
		mycar=new Car3();
		mybus=new Bus();
		mytruck=new Truck3();
		
		mycar.print();
		mybus.print();
		mytruck.print();
		yourcar=mybus;
		yourcar.print();
		yourcar=mytruck;
		yourcar.print();
	}
}
