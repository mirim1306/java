package class_object;

class 자동차{
	String 소유자;
	String 색상;
	String 제조회사;
	void 달리다() {
		System.out.println(소유자+" 달린다.");
	}
	void 정지하다() {
		
	}
}

public class classTest {
	public static void main(String[] args) {
	자동차 김현우 = new 자동차();
	자동차 이미림 = new 자동차();
	
	김현우.소유자 = "김현우";
	김현우.색상 = "빨간색";
	김현우.제조회사 = "현대";
	
	System.out.println(김현우.소유자);
	System.out.println(김현우.색상);
	System.out.println(김현우.제조회사);
	
	김현우.달리다();
	김현우.정지하다();
	
	이미림.달리다();
	이미림.정지하다();
	}
}
