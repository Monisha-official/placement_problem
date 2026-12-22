package string;

public class stringbuffer {

	public static void main(String[] args) {
		//it is built in java class , used to create a mutable without create another object
		 // 1. Create a StringBuffer from a String
		//if we do some method the new object is created . buffer is used to modify the object
        StringBuffer sb = new StringBuffer("Hello");

        // 2. Add text at the end -> "Hello World"
        sb.append(" World");

        // 3. Insert text at a specific index -> "Hello Java World"
        sb.insert(6, "Java ");

        // 4. Replace characters from start index to end-1 -> "Hello Python World"
        sb.replace(6, 10, "Python");

        // 5. Delete characters from start index to end-1 -> "Hello World"
        sb.delete(6, 13);

        // 6. Change a single character at an index -> "hello World"
        sb.setCharAt(0, 'h');

        // 7. Reverse the entire string -> "dlroW olleh"
        sb.reverse();

        // 8. Convert back to a standard String
        String finalStr = sb.toString();
        System.out.println(finalStr);
	}

}
