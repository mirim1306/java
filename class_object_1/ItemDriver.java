package class_object_1;

public class ItemDriver {
	public static void main(String args[]) {
		Client cli1=new Client("홍길동", 100000);
		Item item1=new Item("mouse", 7000, 50);
		cli1.print();
		item1.print();
		
		cli1.purchase(item1, 10);
		cli1.print();
		item1.print();
	}
}
