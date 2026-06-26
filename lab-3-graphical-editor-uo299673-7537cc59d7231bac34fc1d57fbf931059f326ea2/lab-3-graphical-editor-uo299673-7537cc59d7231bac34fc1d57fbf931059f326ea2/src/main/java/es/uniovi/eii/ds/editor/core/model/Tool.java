package es.uniovi.eii.ds.editor.core.model;

public interface Tool {
	void click(int x, int y);
	void move(int x, int y);
	void release(int x, int y);
	String name(); // The name of the tool to be shown in the UI
    void reset(); // Resets the tool to its initial state
}
