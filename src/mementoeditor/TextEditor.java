package mementoeditor;


public class TextEditor {

    private String content;

   
    public TextEditor() {
        this.content = "";
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void appendContent(String text) {
        this.content += text;
    }

 
    public String getContent() {
        return content;
    }

 
    public TextMemento save() {
        return new TextMemento(content);
    }

    public void restore(TextMemento memento) {
        this.content = memento.getContent();
    }
}
