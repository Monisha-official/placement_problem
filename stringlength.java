package string;

public class stringlength {
	public static void main(String[] args) {
		//String s="java";
		//System.out.println(s.length);
//		System.out.println(s.charAt(0));
//		System.out.println(s.charAt(1));
		
//		String s="Programming";
//		System.out.println(s.indexOf("ram"));
//		
//		System.out.println(s.substring(3));
//		System.out.println(s.substring(0, 7));
		
//		String s="Java,Python,sql";
//		String arr[]=s.split(",");
//		for(int i=0;i<arr.length;i++) {
//			System.out.println(arr[i]);
//		}
		
		//interview question 
		String s1=new String("Java");
		String s2=new String("Java");
		System.out.println(s1==s2);//check the object 
		System.out.println(s1.equals(s2));//check the content in each variable
	}
}
