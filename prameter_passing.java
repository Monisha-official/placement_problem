package method;

public class prameter_passing {
	
	static void change(int x) {
		x++;
		System.out.println(x);
	}
	public static void main(String[] args) {
		int a=10;
		change(a);//11
		System.out.println(a);//10
	}

}
