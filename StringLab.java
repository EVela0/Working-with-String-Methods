import java.util.Scanner;

public class StringLab {
    public static void main(String[] args) {
        // Task 1: String Methods
        String str = " Welcome to the Java String Lab! "; // Original string with extra spaces

        // Get the total number of characters including spaces
        System.out.println("Output (Length): " + str.length());

        // Access character at index 7
        System.out.println("Output (Character at index 7): " + str.charAt(7));

        // Extracts the word "Java" from the string
        System.out.println("Output (Substring 'Java'): " + str.substring(17, 21));

        // Convert all characters to uppercase
        System.out.println("Output (Uppercase): " + str.toUpperCase());

        // Convert all characters to lowercase
        System.out.println("Output (Lowercase): " + str.toLowerCase());

        // Find where "Java" first appears
        System.out.println("Output (Index of 'Java'): " + str.indexOf("Java"));

        // Check whether the word "Lab" exists in the string
        System.out.println("Output (Contains 'Lab'): " + str.contains("Lab"));

        // Replace "Java" with a longer phrase
        System.out.println("Output (Replace 'Java' with 'Java Programming'): " + str.replace("Java", "Java Programming"));

        // Split the string by spaces and print non-empty words
        System.out.println("Output (Split by spaces):");
        String[] words = str.split(" ");
        for (String word : words) {
            if (!word.isEmpty()) {
                System.out.println(word);
            }
        }

        // Remove leading and trailing whitespace
        System.out.println("Output (Trimmed): '" + str.trim() + "'");

        // Compare trimmed string to another string (case-sensitive)
        String comparison = "java string lab!";
        System.out.println("Output (Equals): " + str.trim().equals(comparison));

        // Compare ignoring letter casing
        System.out.println("Output (Equals Ignore Case): " + str.trim().equalsIgnoreCase(comparison));

        // Task 2: Loop Challenges with Strings

        // Count vowels using a for loop
        int vowelCount = 0;
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < str.length(); i++) {
            if (vowels.indexOf(str.charAt(i)) != -1) {
                vowelCount++;
            }
        }
        System.out.println("Output (Vowel count): " + vowelCount);

        // Can now check if a word is a palindrome using a while loop
        String word = "racecar";
        int left = 0;
        int right = word.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println("Output (Is '" + word + "' a palindrome?): " + isPalindrome);

        // Should repeatedly ask for a sentence until it contains "Java"
        Scanner scanner = new Scanner(System.in);
        String input;
        do {
            System.out.print("Enter a sentence (must contain 'Java'): ");
            input = scanner.nextLine();
        } while (!input.contains("Java"));
        System.out.println("Output: Thank you!");

        scanner.close(); // Close the scanner to avoid resource leak

        // Task 3: StringBuilder operations
        StringBuilder sb = new StringBuilder("StringBuilder Lab");

        sb.append(" - Learning Java"); // Add more text to the end
        sb.insert(sb.indexOf("Lab") + 3, " is fun"); // Insert after the word "Lab"
        int start = sb.indexOf("Learning");
        sb.delete(start, start + "Learning".length()); // Remove "Learning"
        System.out.println("Output (StringBuilder reversed): " + sb.reverse()); // Reverse the final string

        // Task 4: StringBuffer operations
        StringBuffer sbf = new StringBuffer("Multithreading Lab");

        sbf.append(" - Learning Java"); // Append text
        sbf.insert(sbf.indexOf("Lab") + 3, " is fun"); // Insert after "Lab"
        int s = sbf.indexOf("Learning");
        sbf.delete(s, s + "Learning".length()); // Delete the word "Learning"
        System.out.println("Output (StringBuffer reversed): " + sbf.reverse()); // Reverse everything
    }
}
