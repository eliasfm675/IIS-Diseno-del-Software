package es.uniovi.eii.ds.editor.tools;


import java.util.ArrayDeque;
import java.util.Deque;
public class History{
	private Deque<Command> changes = new ArrayDeque<>();
    private Deque<Command> undos = new ArrayDeque<>();

    public void add(Command change) {
        changes.push(change);
        undos.clear();
    }

    public boolean canUndo() {
        return !changes.isEmpty();
    }

    public void undo() {
    	Command change = changes.pop();
        change.undo();
        undos.push(change);
    }

    public boolean canRedo() {
        return !undos.isEmpty();
    }

    public void redo() {
    	Command change = undos.pop();
        change.redo();
        changes.push(change);
    }
}