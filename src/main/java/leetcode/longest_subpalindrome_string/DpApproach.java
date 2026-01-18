package leetcode.longest_subpalindrome_string;
import org.springframework.stereotype.Service;

@Service
public class DpApproach {
     public String longestPalindrome(String s) {
        int n = s.length();
        int start = 0;
        int maxLength = 1;
        if(n == 1){
            return s;
        }
        boolean[][] dp = new boolean[n][n];
        for(int i = 0;i<n;i++){
            dp[i][i] = true;
        }

        for(int len = 2;len<=n;len++){
            for(int i = 0; i + len - 1 < n;i++){
                int j = i + len - 1;
                if(s.charAt(i) == s.charAt(j)){
                    if(len == 2 || dp[i+1][j-1]){
                        dp[i][j] = true;
                        if (len > maxLength) {
                            start = i;
                            maxLength = len;
                        }

                    }
                }
            }
        }

        return s.substring(start,start + maxLength);

    }
}
