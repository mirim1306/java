package class_object;

import java.util.Scanner;


class Account1 {
        String account;
        int balance;

        public Account1(String acc) {
            account=acc;
            balance=0;
        }

        public void deposit(int amount) {
            balance+=amount;
            System.out.println("입금 확인");
        }

        public void withdraw(int amount) {
            if (amount>0 && amount<=balance) {
                balance-=amount;
                System.out.println("출금 확인");
            } else {
                System.out.println("출금 불가");
            }
        }

        public int getBalance() {
            return balance;
        }

        public String getAccountNumber() {
            return account;
        }

        public String toString() {
            return "계좌번호: "+account+", 잔액: "+balance+"원";
        }
    }

    public class Account_Test {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            Account1[] acc=new Account1[10];
            int num=0;
            int choice;

            do {
                System.out.println("1.계좌 생성  2.입금  3.출금  4.계좌 정보 조회  0.종료");
                System.out.print("선택 : ");
                choice = sc.nextInt();

                switch(choice) {
                    case 1:
                        if(num<acc.length) {
                            System.out.print("계좌 번호 입력: ");
                            String accNum=sc.next();
                            acc[num]=new Account1(accNum);
                            System.out.println(acc[num].toString());
                            num++;
                        } else {
                            System.out.println("더 이상 계좌를 생성할 수 없습니다.");
                        }
                        break;
                    case 2:
                        System.out.print("입금할 계좌 번호 입력 : ");
                        String deposit=sc.next();
                        Account1 deposit1=Account2(acc, num, deposit);
                        if(deposit1!=null) {
                            System.out.print("입금할 금액 입력 : ");
                            int depositAmount=sc.nextInt();
                            deposit1.deposit(depositAmount);
                            System.out.println("현재 계좌 : "+deposit1.toString());
                        } else {
                            System.out.println("계좌를 찾을 수 없습니다.");
                        }
                        break;
                    case 3:
                        System.out.print("출금할 계좌 번호 입력 : ");
                        String withdraw=sc.next();
                        Account1 withdraw1=Account2(acc, num, withdraw);
                        if(withdraw1!=null) {
                            System.out.print("출금할 금액 입력 : ");
                            int withdrawAmount = sc.nextInt();
                            withdraw1.withdraw(withdrawAmount);
                            System.out.println("현재 계좌 : "+withdraw1.toString());
                        } else {
                            System.out.println("계좌를 찾을 수 없습니다.");
                        }
                        break;
                    case 4:
                        System.out.print("조회할 계좌 번호 입력 : ");
                        String searchAcc=sc.next();
                        Account1 searchAccount=Account2(acc, num, searchAcc);
                        if(searchAccount!=null) {
                            System.out.println(searchAccount.toString());
                        } else {
                            System.out.println("계좌를 찾을 수 없습니다.");
                        }
                        break;
                    case 0:
                        System.out.println("프로그램을 종료합니다.");
                        break;
                    default:
                        System.out.println("잘못된 선택입니다. 다시 시도하세요.");
                        break;
                }
            } while(choice!=0);

            sc.close();
        }

         static Account1 Account2(Account1[] acc, int num, String accountNumber) {
            for(int i=0; i<num; i++) {
                if(acc[i].getAccountNumber().equals(accountNumber)) {
                    return acc[i];
                }
            }
            return null;
        }
    }
 