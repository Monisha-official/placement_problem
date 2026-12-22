package string;

public class stringbuilder {
	public static void main(String[] args) {
		//Pass your String into the StringBuilder constructor. You can then modify, 
		//insert, delete, or reverse characters directly in place
		//string builder is mutable
		//without creating new object
		        String str = "Hello";

		        // 1. Convert String to mutable StringBuilder
		        StringBuilder sb = new StringBuilder(str);

		        // 2. Modify it directly
		        sb.append(" Java");          // "Hello Java"
		        sb.setCharAt(0, 'h');        // "hello Java"
		        sb.insert(5, ",");           // "hello, Java"
		        sb.delete(5, 6);             // "hello Java"
		        sb.reverse();                // "avaJ olleh"
                sb.length();
		        // 3. Convert back to String (if needed)
		        String result = sb.toString();
		        System.out.println(result);
		        

	}
}
