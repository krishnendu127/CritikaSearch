package SearchEngine;

import Indexer.IndexerPipeline;
import Model.Document;
import Storage.DocumentStore;

import java.util.HashSet;

public class Engine {
    DocumentStore documentStore = new DocumentStore();
    IndexerPipeline indexerPipeline = new IndexerPipeline();

    public void saveDocument(Document document) {
        documentStore.saveDocument(document);
        indexerPipeline.runIndexer(document);
    }

    public void runSearch(String queryTerm) {
        HashSet<Integer> docIds = indexerPipeline.runSearch(queryTerm);
        if(docIds != null){
            for(Integer docId : docIds){
                System.out.println(docId);
            }
        }
        else System.out.println("No search results found");
    }
}
