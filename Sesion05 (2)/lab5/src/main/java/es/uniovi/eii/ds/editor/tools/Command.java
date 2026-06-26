package es.uniovi.eii.ds.editor.tools;

public class Command {
	private Runnable redoAction;
	private Runnable undoAction;
	public Command(Runnable redoAction, Runnable undoAction ) {
		this.redoAction = redoAction;
		this.undoAction = undoAction;
	}
	
	public void undo() {
		undoAction.run();
	}
	public void redo() {
		redoAction.run();
	}

}
