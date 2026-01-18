package leetcode.longest_subpalindrome_string;

import org.springframework.stereotype.Service;

/**
 * Service that contains the original palindrome algorithm with only syntax
 * fixes.
 * No functional changes were made to the algorithm itself.
 */
@Service
public class BruteForceApproach {

    public String longestPalindrome(String s) {
        // 1. Handle null or empty string
        if (s == null || s.length() == 0) {
            return "";
        }

        // 2. Handle single character
        if (s.length() == 1) {
            return s;
        }

        char[] arr = s.toCharArray();
        // 3. Initialize with the first character.
        // For "ac", this ensures we return "a" instead of "".
        String longestPalindrome = String.valueOf(arr[0]);
        int longestLength = 1;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    if (checkIfPalindrome(getArrayFromPointers(s, i, j))) {
                        if (isLongest(i, j, longestLength)) {
                            longestPalindrome = s.substring(i, j + 1);
                            longestLength = j - i + 1;
                        }
                    }
                }
            }
        }
        return longestPalindrome;
    }

    private boolean isLongest(int i, int j, int prevLongestLength) {
        int currentLength = j - i + 1;

        if (currentLength > prevLongestLength) {

            return true;
        } else {
            return false;
        }
    }

    private char[] getArrayFromPointers(String s, int i, int j) {
        String sub = s.substring(i, j + 1);
        return sub.toCharArray();
    }

    private boolean checkIfPalindrome(char[] subArray) {
        int n = subArray.length;
        for (int i = 0; i < n / 2; i++) {
            if (subArray[i] != subArray[n - 1 - i]) {
                return false;
            }
        }
        return true;
    }
}
