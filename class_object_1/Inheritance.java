package class_object_1;

class A{
	int x;
}
class B extends A{
	//String x;
}

public class Inheritance {
	public static void main(String agrs[]) {
		B b=new B();
		b.x=100;
		System.out.println("b.x="+b.x);
	}
}
