package class_object;

class Student{
	String name;
	int grade;
	int ban;
	int number;
	String telephone;
	void info() {
		System.out.println("학생의 이름은 "+name+"이고, "+grade+"학년입니다.");
	}
}

public class ClassExam {
	public static void main(String[] args) {
		Student kim=new Student();
		kim.name="김현우";
		kim.grade=2;
		kim.info();
		Student min=new Student();
		min.name="민미림";
		min.grade=1;
		min.info();
	}
}
