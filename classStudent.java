package oops;
class students{
	private int rollno;
	private String name;
	public void setData(int r,String n) {
		rollno=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll no "+rollno);
		System.out.println("name "+name);
	}
}
public class classStudent {

	public static void main(String[] args) {
		students s=new students();
		s.setData(101,"ana");
		s.display();
	}

}
