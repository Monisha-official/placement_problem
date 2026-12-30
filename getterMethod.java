package oops;
class student1{
	private int age;//this.age
	public void setage(int age) {//age
		this.age=age;//class instant variable this.age
		//method local paarameter int age
	}
	public int getage() {//retrive value
		return age;
	}
}
public class getterMethod {

	public static void main(String[] args) {
		student1 s=new student1();
		s.setage(21);
		System.out.println(s.getage());
	}

}
//this=>current object refer pannu