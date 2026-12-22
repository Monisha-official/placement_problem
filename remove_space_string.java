package string;

public class remove_space_string {

	public static void main(String[] args) {
		String s="hello world";
		if(s.matches("[\\s]+")) {
			System.out.println("no space");
		}
		else {
			System.out.println("space");
		}
		System.out.println("After removal");
		String result=s.replaceAll("[\\s]", "");
		System.out.println(result);
	}

}
