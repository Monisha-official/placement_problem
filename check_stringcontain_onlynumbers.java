package string;

public class check_stringcontain_onlynumbers {

	public static void main(String[] args) {
		String s="123454p";
		if(s.matches("[0-9]+")) {
			System.out.println("only numbers");
			
		}
		else {
			System.out.println("contain other characters");
		}
	}

}
