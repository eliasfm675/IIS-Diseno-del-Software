package es.uniovi.eii.ds.editor.geometry;

/*
    Represents a rectangular region on the screen, typically created as a result
    of user interaction with the mouse in the drawing area. When the mouse button
    is pressed, an empty bounds is initialised at that point (0×0). As the mouse
    is dragged, it is continuously updated to include the current position,
    allowing dragging in any direction.
 */
public class Bounds {

    private Point start;
    private Point end;

    public Bounds(int x, int y) {
        start = new Point(x, y);
        end = new Point(start);
    }

    public void resizeTo(int x, int y) {
        end = new Point(x, y);
    }

    // Returns the top-left corner of the bounds, regardless of the start and
    // end points.
    public Point topLeft() {
        int x = Math.min(start.x(), end.x());
        int y = Math.min(start.y(), end.y());
        return new Point(x, y);
    }

    // Returns the bottom-right corner of the bounds, regardless of the start
    // and end points.
    public Point bottomRight() {
        int x = Math.max(start.x(), end.x());
        int y = Math.max(start.y(), end.y());
        return new Point(x, y);
    }

    public int width() {
        return Math.abs(start.x() - end.x());
    }

    public int height() {
        return Math.abs(start.y() - end.y());
    }

    @Override
    public String toString() {
        return "Bounds: " + topLeft() + " - " + bottomRight();
    }
}
