import Model.Document;
import SearchEngine.Engine;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Engine searchEngine = new Engine();
    public static void main(String[] args) {
        System.out.println("Save documents first");
        Document doc1 = new Document(
                1,
                "Learning Java",
                "Java is an object oriented programming language"
        );

        Document doc2 = new Document(
                2,
                "Learning Python",
                "Python is easy to learn"
        );
        searchEngine.saveDocument(doc1);
        searchEngine.saveDocument(doc2);
        System.out.println("running query for the term python");
        searchEngine.runSearch("java");
    }
}