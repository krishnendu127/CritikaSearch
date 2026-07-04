package Model;

public class Document {
    int Id;
    String title;
    String body;

    public Document(int Id, String title, String body){
        this.Id=Id;
        this.title=title;
        this.body=body;
    }

    public int getId() {
        return Id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }
}
