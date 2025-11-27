package class_object;

import java.util.Scanner;

class SavingAccount{
    static private double annualInterest=3;
    static private int account_number=1;
    private int balance;
	@SuppressWarnings("unused")
	private int account;

	SavingAccount(int balance) {
	    account=account_number++;
	    this.balance=balance;
	}
	void calMonthIntersert() {
	    balance+=(int)(balance*(annualInterest/12));
	}
	int getBalance() {
	    return balance;
	}
	static void updateInterset(double annual) {
	    annualInterest = annual;
	}
}
public class Bank_Fixed_Deposits {
	public static void main(String args[]) {
		try (Scanner sc = new Scanner(System.in)) {
		}
	}

}
