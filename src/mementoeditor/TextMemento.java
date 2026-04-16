package mementoeditor;


public class TextMemento implements IMemento {

    private final String content;


    TextMemento(String content) {
        this.content = content;
    }


    String getContent() {
        return content;
    }
}
