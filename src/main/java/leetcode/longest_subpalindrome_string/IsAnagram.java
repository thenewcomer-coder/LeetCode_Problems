package leetcode.longest_subpalindrome_string;
import org.springframework.stereotype.Service;

@Service
public class IsAnagram {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] intArray = new int[26];
        getCharFreqPlus(s,intArray);
        getCharFreqMinus(t,intArray);
        for(int n : intArray){
            if(n!=0){
                return false;
            };
        }
        return true;

    }
    private void getCharFreqPlus(String input,int[] freq){
        for (char ch : input.toCharArray()){
            freq[ch - 'a']++;
        }
    }
    private void getCharFreqMinus(String input,int[] freq){
        for (char ch : input.toCharArray()){
            freq[ch - 'a']--;
        }
    }
    
}
