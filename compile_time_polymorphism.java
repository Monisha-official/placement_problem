package polymorphism;
class calculator{
	int add(int a,int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
	double add(double a, double b) {
		return a+b;
	}
}
public class compile_time_polymorphism {

	public static void main(String[] args) {
		calculator a=new calculator();
		System.out.println(a.add(10,20));
		System.out.println(a.add(10,20,30));
		System.out.println(a.add(20.3,34.5));
	}

}
