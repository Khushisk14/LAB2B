import java.util.*;
public class StringOperations3A {

	    public static void main(String[] args) {

	        // 1. String Creation and Basic Operations
	        String s1 = "Hello";
	        String s2 = new String("World");
	        System.out.println("String1: " + s1);
	        System.out.println("String2: " + s2);

	        // 2. Length and Character Access
	        System.out.println("Length of s1: " + s1.length());
	        System.out.println("Character at index 2: " + s1.charAt(2));

	        // 3. String Comparison
	        String s3 = "hello";
	        System.out.println("Equals: " + s1.equals(s3));
	        System.out.println("Equals Ignore Case: " + s1.equalsIgnoreCase(s3));

	        // 4. String Searching
	        String text = "Java Programming Language";
	        System.out.println("Contains 'Java': " + text.contains("Java"));
	        System.out.println("Index of 'Pro': " + text.indexOf("Pro"));

	        // 5. Substring Operations
	        System.out.println("Substring (0-4): " + text.substring(0, 4));

	        // 6. String Modification
	        String modified = text.replace("Java", "Python");
	        System.out.println("After replace: " + modified);

	        // 7. Whitespace Handling
	        String space = "   Java World   ";
	        System.out.println("Before trim: '" + space + "'");
	        System.out.println("After trim: '" + space.trim() + "'");

	        // 8. String Concatenation
	        String concat = s1.concat(" ").concat(s2);
	        System.out.println("Concatenated: " + concat);

	        // 9. String Splitting
	        String sentence = "Java is easy and powerful";
	        String[] words = sentence.split(" ");
	        System.out.println("Split words:");
	        for (String w : words) {
	            System.out.println(w);
	        }

	        // 10. StringBuilder Demo
	        StringBuilder sb = new StringBuilder("Hello");
	        sb.append(" Java");
	        sb.append(" World");
	        System.out.println("StringBuilder: " + sb);

	        // 11. String Formatting
	        String name = "Student";
	        int marks = 85;
	        String formatted = String.format("Name: %s, Marks: %d", name, marks);
	        System.out.println("Formatted: " + formatted);

	        // 12. Email Validation
	        String email = "student@gmail.com";

	        if (email.contains("@") &&
	            email.startsWith("student") &&
	            email.endsWith(".com")) {
	            System.out.println("Valid Email");
	        } else {
	            System.out.println("Invalid Email");
	        }
	    }
	}

