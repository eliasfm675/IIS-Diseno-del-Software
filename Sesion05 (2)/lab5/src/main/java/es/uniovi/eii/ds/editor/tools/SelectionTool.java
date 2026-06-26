package es.uniovi.eii.ds.editor.tools;

import es.uniovi.eii.ds.editor.core.*;
import es.uniovi.eii.ds.editor.geometry.Point;

public class SelectionTool implements Tool {

    private Editor editor;
    private Figure figure;
    private Point lastPosition;

    public SelectionTool(Editor editor) {
        this.editor = editor;
    }
 
    @Override
    public String name() {
        return "Selection";
    }

    @Override
    public void reset() {
        figure = null;
        lastPosition = null;
    }

    @Override
    public void clickedOn(int x, int y) {
        figure = editor.drawing().findFigureAt(x, y);
        lastPosition = new Point(x, y);
    }

    @Override
    public void movedTo(int x, int y) {
        move(x, y);
    }

    @Override
    public void releasedOn(int x, int y) {
        if (isDragging()) {
            int dx = x - lastPosition.x();
            int dy = y - lastPosition.y();
            figure.moveBy(dx, dy);

            // Crear comando para mover figura
            editor.pushCommand(new Command(
                () -> figure.moveBy(dx, dy),     // redo
                () -> figure.moveBy(-dx, -dy)    // undo
            ));

            lastPosition = null;
            editor.toolDone();
        }
    }


    private void move(int x, int y) {
        if (isDragging()) {
            figure.moveBy(x - lastPosition.x(), y - lastPosition.y());
            lastPosition = new Point(x, y);
        }
    }

    private boolean isDragging() {
        return figure != null;
    }
}
