package class_object;

import java.util.Scanner;

class Account {
    String account;
    double balance;

    public Account(String acc, double balance1) {
        account=acc;
        balance=balance1;
    }
    public void deposit(double amount) {
        if(amount>0) {
            balance+=amount;
            System.out.println("입금 확인");
        } else{
            System.out.println("입금 불가");
        }
    }
    public void withdraw(double amount) {
        if(amount>0&&amount<=balance) {
            balance-=amount;
            System.out.println("출금 확인");
        } else{
            System.out.println("출금 불가");
        }
    }
    public double Balance() {
        return balance;
    }
}

public class AccountTest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("계좌 번호 입력 : ");
        String account=sc.nextLine();

        System.out.print("초기 잔액 입력 : ");
        double Balance=sc.nextDouble();

        Account account1=new Account(account, Balance);

        System.out.print("입금할 금액 입력 : ");
        double deposit1=sc.nextDouble();
        account1.deposit(deposit1);

        System.out.print("출금할 금액 입력 : ");
        double withdraw1=sc.nextDouble();
        account1.withdraw(withdraw1);

        System.out.println("최종 잔액 : "+account1.Balance()+"원");

        sc.close();
    }
}
