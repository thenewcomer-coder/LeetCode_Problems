package leetcode.longest_subpalindrome_string;

public class SimpleRunner {
    public static void main(String[] args) {
        BruteForceApproach service = new BruteForceApproach();
        String input = "babad";
        System.out.println("Checking palindrome for input: " + input);
        String result = service.longestPalindrome(input);
        System.out.println("Result: " + result);
    }
}
