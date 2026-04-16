package mementoeditor;

import java.util.Stack;

public class History {

    private final Stack<TextMemento> historial;

    public History() {
        this.historial = new Stack<>();
    }


    public void save(TextMemento memento) {
        historial.push(memento);
        System.out.println("  [Historial] Checkpoint guardado. Total checkpoints: " + historial.size());
    }

    public TextMemento undo() {
        if (historial.isEmpty()) {
            return null;
        }
        TextMemento memento = historial.pop();
        System.out.println("  [Historial] Deshaciendo... Checkpoints restantes: " + historial.size());
        return memento;
    }

    public boolean hasHistory() {
        return !historial.isEmpty();
    }

    public int size() {
        return historial.size();
    }
}
