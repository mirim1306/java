package class_object_1;

public class Item {
	private static String name;
	private int price;
	private int quantety;
	int sum;
	Item(String name, int price, int quantety){
		Item.name=name;
		this.price=price;
		this.quantety=quantety;
	}
	void setName(String name){
		Item.name=name;
	}
	void setPrice(int price) {
		this.price=price;
	}
	void setQuantety(int quantety) {
		this.quantety=quantety;
	}
	static String getName() {
		return name;
	}
	int getPrice() {
		return price;
	}
	int getQuantety() {
		return quantety;
	}
	int Sales(int sale) {
		if(quantety>=sale) {
			sum=(price*sale);
		}
		return sum;
	}
	void print() {
		System.out.println("제품 이름 : "+name+"\t가격 : "+price+"\t수량 : "+quantety+"\t매출 : "+Client.purchase);
	}
}
