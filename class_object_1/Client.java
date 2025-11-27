package class_object_1;

public class Client {
	String name;
	int c_money;
	static int purchase;
	String ItemName;
	int ItemQuantety;
	Client(String name, int c_money){
		this.name=name;
		this.c_money=c_money;
	}
	void nameScore(String name) {
		this.name=name;
	}
	void c_moneyScore(int c_money) {
		this.c_money=c_money;
	}
	void purchase(Item item1, int quantety) {
		int sum=item1.getPrice()*quantety;
		int sum1=item1.getQuantety()*quantety;
		if(this.c_money>=sum) {
			this.c_money-=sum;
			ItemName=Item.getName();
			quantety-=sum1;
			ItemQuantety=item1.getQuantety();
		}
		else sum=0;
		purchase+=sum;
	}
	void print() {
		System.out.println("고객 이름 : "+this.name+"\t제품 이름 : "+Item.getName()+"\t사이버 머니 : "+this.c_money);
	}
}
