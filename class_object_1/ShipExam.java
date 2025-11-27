package class_object_1;

public abstract class ShipExam {
	public abstract int Passengers();
	public abstract int Luggage();
}

class StudentShip extends ShipExam {
	private String name;
	private int maxPassengers;
	private int maxLuggage;

 public StudentShip(String name, int maxPassengers, int maxLuggage) {
     this.name=name;
     this.maxPassengers=maxPassengers;
     this.maxLuggage=maxLuggage;
 }
 public int Passengers() {
     return maxPassengers;
 }
 public int Luggage() {
     return maxLuggage;
 }
 public String getName() {
     return name;
 }

 public static void main(String[] args) {
     StudentShip myShip = new StudentShip("학생선박", 10, 10);
     System.out.println("배의 이름 : "+myShip.getName());
     System.out.println("최대 탑승 인원 : "+myShip.Passengers()+"명");
     System.out.println("최대 적재량 : "+myShip.Luggage()+"kg");
 }
}
