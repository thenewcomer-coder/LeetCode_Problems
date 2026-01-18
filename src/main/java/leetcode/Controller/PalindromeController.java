package leetcode.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import leetcode.longest_subpalindrome_string.IsAnagram;
import leetcode.longest_subpalindrome_string.TopKElements;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PalindromeController {
    private final IsAnagram isAnagram;
    private final TopKElements topKElements;

    @GetMapping("/palindrome")
    public void getLongest(@RequestParam String input3,@RequestParam String input2) {
        int[] input = {1,1,1,2,2,3};
        int k = 2;
        int[] longest = topKElements.topKFrequent(input,k);
        System.out.println(longest);
    }

}
