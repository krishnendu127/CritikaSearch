package Storage;

import Model.Document;

import java.util.HashMap;

public class DocumentStore {
    HashMap<Integer, Document> documentMap = new HashMap<>();

    public void saveDocument(Document document) {
        documentMap.put(document.getId(), document);
    }

    public Document findDocument(int Id) {
        if(documentMap.containsKey(Id)) return documentMap.get(Id);
        return null;
    }

    public void deleteDocument(int Id) {
        documentMap.remove(Id);
    }
}
