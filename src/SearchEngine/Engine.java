package SearchEngine;

import Indexer.IndexerPipeline;
import Model.Document;
import Model.DocumentFrequencyPair;
import Storage.DocumentStore;
import Tokenizer.TokenizerPipeline;

import java.util.*;

public class Engine {
    DocumentStore documentStore = new DocumentStore();
    IndexerPipeline indexerPipeline = new IndexerPipeline();
    TokenizerPipeline tokenizerPipeline = new TokenizerPipeline();
    HashMap<Integer, Integer> documentFrequencyMap = new HashMap<>();
    PriorityQueue<DocumentFrequencyPair> documentFrequencyPairPriorityQueue = new PriorityQueue<>((a,b) -> Integer.compare(b.frequency, a.frequency));

    public void saveDocument(Document document) {
        documentStore.saveDocument(document);
        indexerPipeline.runIndexer(document);
    }

    public void runSearch(String queryTerm) {
        List<String> tokenizedQueryTerms = tokenizerPipeline.runPipeline(queryTerm);
        for(String term : tokenizedQueryTerms) {
            HashSet<Integer> docIds = indexerPipeline.runSearch(term);
            for(int docId : docIds) {
                documentFrequencyMap.put(docId, documentFrequencyMap.getOrDefault(docId,0)+1);
            }
        }
        for(Map.Entry<Integer, Integer> entry : documentFrequencyMap.entrySet()){
            documentFrequencyPairPriorityQueue.add(new DocumentFrequencyPair(entry.getKey(), entry.getValue()));
        }
        if(documentFrequencyPairPriorityQueue.isEmpty()) {
            System.out.println("No search results found");
            return;
        }
        while(!documentFrequencyPairPriorityQueue.isEmpty()) {
            DocumentFrequencyPair documentFrequencyPair = documentFrequencyPairPriorityQueue.remove();
            System.out.println(documentFrequencyPair.docId);
        }
    }
}
