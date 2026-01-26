package leetcode.longest_subpalindrome_string;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class EncoderDecoder {

    // @PostConstruct
    // public void runOnStartup() {
    //     System.out.println("Running EncoderDecoder test on startup...");
    //     List<String> result = decode("10!@#$%^&*()#");
    //     System.out.println("Decoded: " + result);
    // }

    public List<String> decode(String str) {
        List<String> decodedList = new ArrayList<>();
        for (int i = 0; i < str.length(); ) {
            int delimiterIndex = str.indexOf("#", i);
            String lengthStr = str.substring(i, delimiterIndex);
            int length = Integer.parseInt(lengthStr);
            
            i = delimiterIndex + 1;
            String content = str.substring(i, i + length);
            decodedList.add(content);
            i = i + length;
        }
        return decodedList;
    }

}
