package es.uniovi.eii.ds.editor.tools;

import es.uniovi.eii.ds.editor.core.*;
import es.uniovi.eii.ds.editor.geometry.*;

public abstract class AbstractCreationTool implements Tool {

    private Editor editor;
    private Bounds bounds;

    protected AbstractCreationTool(Editor editor) {
        this.editor = editor;
    }

    @Override
    public void reset() {
        bounds = null;
    }

    @Override
    public void clickedOn(int x, int y) {
        bounds = new Bounds(x, y);
    }

    @Override
    public void movedTo(int x, int y) {
        if (isDragging()) {
            bounds.resizeTo(x, y);
        }
    }

    private boolean isDragging() {
        return bounds != null;
    }

    @Override
    public void releasedOn(int x, int y) {
        if (!isDragging())
            return;
        bounds.resizeTo(x, y);
        Figure figure = createFigure(bounds);
        editor.drawing().addFigure(figure);

        // Registramos comando para undo/redo
        editor.pushCommand(new Command(
            () -> editor.drawing().addFigure(figure),   // redo
            () -> editor.drawing().removeFigure(figure) // undo
        ));

        editor.toolDone();
    }


    protected abstract Figure createFigure(Bounds bounds);
}
