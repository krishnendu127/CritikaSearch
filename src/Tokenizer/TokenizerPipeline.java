package Tokenizer;

import java.util.List;

public class TokenizerPipeline {
    Tokenizer tokenizer = new Tokenizer();

    public List<String> runPipeline(String input) {
        input = input.toLowerCase();
        List<String> output = tokenizer.tokenizeString(input);
        return output;
    }
}
