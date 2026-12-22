package string;

public class remove_special_character {

	public static void main(String[] args) {
		String s="Hello123@#java";
		String result=s.replaceAll("[^a-zA-Z0-9]","");//remove all except alphabet and numbers
		//("")=>replace in empty string
		System.out.println(result);
	}

}
