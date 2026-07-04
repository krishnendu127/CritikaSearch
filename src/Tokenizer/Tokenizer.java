package Tokenizer;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Tokenizer {

    public List<String> tokenizeString(String input) {
        List<String> tokenizedString = new ArrayList<>();
        StringTokenizer stringTokenizer = new StringTokenizer(input," ");
        while(stringTokenizer.hasMoreTokens()) {
            tokenizedString.add(stringTokenizer.nextToken());
        }
        return tokenizedString;
    }
}
