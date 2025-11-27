package class_object;

class Student2{
	private String name;
	private int grade;
	public Student2() {}
	public Student2(String name) {
		this.name=name;
	}
	public Student2(String name, int grade) {
		this(name);
		this.grade=grade;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return this.name;
	}
	public void setGrade(int grade) {
		if(grade>=1&&grade<=3)
			this.grade=grade;
		else System.out.println("우리 학교는 1~3학년까지 밖에 없습니다.");
	}
	public int getGrade() {
		return this.grade;
	}
}

public class StudentExam {
	public static void main(String args[]) {
		Student2 kim=new Student2("김현우");
		kim.setGrade(2);
		Student2 jang=new Student2("장민재", 3);
		System.out.println("학생의 이름은 "+kim.getName()+"이고, "+kim.getGrade()+"학년입니다.");
		System.out.println("학생의 이름은 "+jang.getName()+"이고, "+jang.getGrade()+"학년입니다.");
		kim.setGrade(5);
		System.out.println("학생의 이름은 "+kim.getName()+"이고, "+kim.getGrade()+"학년입니다.");
	}
}
