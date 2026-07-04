package Indexer;

import java.util.*;

public class InvertedIndexer {
    HashMap<String, HashSet<Integer>> indexMap = new HashMap<>();

    public void indexString(Integer documentId, List<String> input) {
        for(String str : input) {
            HashSet<Integer> docIds = new HashSet<>();
            if(indexMap.containsKey(str)) {
                docIds = indexMap.get(str);
            }
            docIds.add(documentId);
            indexMap.put(str, docIds);
        }
    }

    public HashSet<Integer> fetchDocumentIds(String input) {
        if(indexMap.containsKey(input)) {
            return indexMap.get(input);
        }
        return null;
    }

    public void removeDocument(int docId) {
        for(Map.Entry<String, HashSet<Integer>> entry : indexMap.entrySet()){
            for( int id : entry.getValue()) {
                if(id == docId){
                    HashSet<Integer> set = entry.getValue();
                    set.remove(docId);
                    indexMap.put(entry.getKey(), set);
                }
            }
        }
    }
}
