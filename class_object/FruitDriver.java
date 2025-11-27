package class_object;

class Fruit{
	int apple;
	int straw;
	int grapes;
	int sum;
	public Fruit(int apple, int straw, int grapes) {
		this.apple=apple;
		this.straw=straw;
		this.grapes=grapes;
	}
	public int count() {
		sum=apple+straw+grapes;
		return sum;
	}
}

public class FruitDriver {
	public static void main(String args[]) {
		int total;
		Fruit fl=new Fruit(30,30,30);
		total=fl.count();
		System.out.println("fl의 총갯수 "+total);
		System.out.println("사과의 총갯수 "+fl.apple);
		System.out.println("딸기의 총갯수 "+fl.straw);
		System.out.println("포도의 총갯수 "+fl.grapes);
		fl.apple=50;
		System.out.println("fl의 총갯수 "+total);
		System.out.println("사과의 총갯수 "+fl.apple);
		total=200;
		System.out.println("fl의 총갯수 "+total);
	}
}
