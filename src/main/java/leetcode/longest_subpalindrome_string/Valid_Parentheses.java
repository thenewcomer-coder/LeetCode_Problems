package leetcode.longest_subpalindrome_string;

import java.util.ArrayDeque;
import java.util.Deque;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class Valid_Parentheses {

    // @PostConstruct
    // public void runOnStartup() {
    //     System.out.println("Running test on startup...");
    //     boolean result = isValid("([{}])");
    //     System.out.println("Decoded: " + result);
    // }

    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char curr : s.toCharArray()) {
            if (curr == ')' || curr == '}' || curr == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                if ((curr == ')' && open != '(') ||
                        (curr == '}' && open != '{') ||
                        (curr == ']' && open != '[')) {
                    return false;
                }
            } else {
                stack.push(curr);
            }
        }
        return stack.isEmpty();
    }
}
