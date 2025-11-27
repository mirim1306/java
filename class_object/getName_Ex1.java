package class_object;

import java.util.Scanner;

class Person{
	String LastName;
	String FirstName;
	Person(String getLastName, String getFirstName){
		this.LastName=getLastName;
		this.FirstName=getFirstName;
	}
	String getLastname() {
		return LastName;
	}
	String getFirstname() {
		return FirstName;
	}
	int getLength() {
		return LastName.length()+FirstName.length();
	}
}

public class getName_Ex1 {
	public static void main(String args[]) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("성 입력 : ");
			String get1=sc.next();
			
			System.out.print("이름 입력 : ");
			String get2=sc.next();
			
			Person name=new Person(get1, get2);
			
			System.out.print("성은 "+name.getLastname()+"이고 이름은 "+name.getFirstname()+"이다, 이름의 길이는 "+name.getLength()+"입니다.");
		}
	}
}
