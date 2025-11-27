package class_object;

class Stu {
	public String name;
	int grade;
	int ban;
	int number;
	String telephone;
	void info() {
		System.out.println("학생의 이름은 "+name+"이고, 학년은 "+grade+"이고, 전화번호는 "+telephone+"입니다.");
	}
}

public class MemberExam {
	public static void main(String[] args) {
		Stu kim=new Stu();
		kim.name="김현우";
		kim.grade=2;
		kim.telephone="111-1111";
		kim.info();
		Stu min=new Stu();
		min.name="민미림";
		min.grade=1;
		min.telephone="111-1111";
		min.info();
	}
}
