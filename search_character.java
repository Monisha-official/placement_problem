package string;

public class search_character {
	public static void main(String[] args) {
		String s="hello";
		char ch='s';
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			if(ch==s.charAt(i)) {
				found=true;
				break;
				
			}
			
		}
		if(found==true) {
			System.out.println("character is found");
		}
		else {
			System.out.println("Not found");
		}
	}
}
