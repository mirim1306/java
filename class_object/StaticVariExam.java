package class_object;

public class StaticVariExam {
	public static void main(String[] args) {
		@SuppressWarnings("unused")
		Stu1 kim=new Stu1();
		@SuppressWarnings("unused")
		Stu1 jang=new Stu1();
		@SuppressWarnings("unused")
		Stu1 bak=new Stu1();
		System.out.println("생성된 학생 객체 수는 "+Stu1.count+"입니다.");
	}
}
class Stu1{
	String name;
	int grade;
	static int count=0;
	public Stu1() {
		count++;
	}
}