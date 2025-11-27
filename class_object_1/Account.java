package class_object_1;

public class Account {
	int a_number;
	int balance;
	int getBalance(){
		return balance;
	}
	void deposit() {
		balance+=balance;
	}
	void withdraw() {
		balance-=balance;
	}
	void printBalance() {
		System.out.println(a_number+"계좌의 현재 잔고: "+balance);
	}
}
