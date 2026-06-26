package es.uniovi.eii.ds.editor.core;

public interface Tool {
    void clickedOn(int x, int y);
    void movedTo(int x, int y);
    void releasedOn(int x, int y);
    String name(); // The name of the tool to be shown in the UI
    void reset(); // Resets the tool to its initial state
}
