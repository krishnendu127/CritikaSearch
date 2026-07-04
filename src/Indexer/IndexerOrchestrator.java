package Indexer;

import Model.Document;
import Tokenizer.TokenizerPipeline;

import java.util.HashSet;
import java.util.List;

public class IndexerOrchestrator {
    TokenizerPipeline tokenizerPipeline = new TokenizerPipeline();
    InvertedIndexer invertedIndexer = new InvertedIndexer();

    public void runIndexer(Document document) {
        List<String> tokenizedTitle = tokenizerPipeline.runPipeline(document.getTitle());
        List<String> tokenizedBody = tokenizerPipeline.runPipeline(document.getBody());
        invertedIndexer.indexString(document.getId(), tokenizedTitle);
        invertedIndexer.indexString(document.getId(), tokenizedBody);
    }

    public HashSet<Integer> runSearch(String queryTerm) {
        if(invertedIndexer.indexMap.containsKey(queryTerm)) {
            return invertedIndexer.indexMap.get(queryTerm);
        }
        return null;
    }
}
