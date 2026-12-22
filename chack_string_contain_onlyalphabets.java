package string;

public class chack_string_contain_onlyalphabets {

	public static void main(String[] args) {
		String s="amhbcyuwe";
		if(s.matches("[a-zA-Z]+")) {
			System.out.println("contain alphabet");
		}
		else {
			System.out.println("contain another character");
		}
	}

}
