package sampleProgramsString;

public class newProgramRegex {
public static void main(String[] args) {
	 // Test strings
    String digit = "5";
    String word = "hello123";
    String name = "Java";
    String notName = "java";

    // Patterns
    String digitPattern = "\\d";        // any single digit
    String wordPattern = "\\w+";        // one or more word characters
    String uppercasePattern = "^[A-Z].*"; // starts with uppercase

    // Check digit
    System.out.println(digit + " matches \\d ? " + digit.matches(digitPattern));

    // Check word
    System.out.println(word + " matches \\w+ ? " + word.matches(wordPattern));

    // Check string starting with uppercase
    System.out.println(name + " matches ^[A-Z].* ? " + name.matches(uppercasePattern));
    System.out.println(notName + " matches ^[A-Z].* ? " + notName.matches(uppercasePattern));
}
}

