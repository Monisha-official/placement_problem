package string;

public class remove_duplicate {

	public static void main(String[] args) {
		String s="Programming";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(result.indexOf(ch)==-1) {//-1=>not found(nothing same element)
				result=result+ch;
			}
		}
		System.out.println(result);
	}

}
//• indexOf(ch) searches result for the character ch. If ch is not in result yet, it returns -1.
//• If ch is already inside result, it returns its index (0 or higher), so the if block skips it.
