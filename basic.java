package method;

public class basic {
	static void greet() {
		System.out.println("Hello strudent");
		System.out.println("welcome to java");
	}
	public static void main(String[] args) {
		greet(); //user definedfunction
		double result=Math.sqrt(25);//preddefined function
		System.out.println(result);
	}

}

//modifier returnType methodName(parameter1, parameter2) {
// Method body: code to execute
//return value; // Required if returnType is not void
//}

//Use void if the method performs an action (like printing) and returns nothing.