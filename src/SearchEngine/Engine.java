package SearchEngine;

import Indexer.IndexerOrchestrator;
import Model.Document;
import Storage.DocumentStore;

import java.util.HashSet;

public class Engine {
    DocumentStore documentStore = new DocumentStore();
    IndexerOrchestrator indexerOrchestrator = new IndexerOrchestrator();

    public void saveDocument(Document document) {
        documentStore.saveDocument(document);
        indexerOrchestrator.runIndexer(document);
    }

    public void runSearch(String queryTerm) {
        HashSet<Integer> docIds = indexerOrchestrator.runSearch(queryTerm);
        if(docIds != null){
            for(Integer docId : docIds){
                System.out.println(docId);
            }
        }
        else System.out.println("No search results found");
    }
}
