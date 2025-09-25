interface Prototype extends Cloneable {
    Prototype clone();
}

class Document implements Prototype {
    private String content;

    public Document(String content) {
        this.content = content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void show() {
        System.out.println("Document content: " + content);
    }

    @Override
    public Prototype clone() {
        // return super.clone(); // would do a shallow copy
        return new Document(this.content); // deep copy here
    }
}


public class PrototypeExample {
    public static void main(String[] args) {
        Document d1 = new Document("Original Document");
        Document d2 = (Document) d1.clone();
        d2.setContent("Cloned Document");
        d1.show(); // Output: Original Document
        d2.show(); // Output: Cloned Document
    }    
}