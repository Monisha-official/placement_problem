package oops;
class studentclass{
	int id;
	String name;
}
public class student {
	public static void main(String[] args) {
		studentclass s1=new studentclass();
		studentclass s2=new studentclass();
		s1.id=101;
		s1.name="Arun";
		s2.id=101;
		s2.name="Arun";
		System.out.println(s1==s2);
	}

}
