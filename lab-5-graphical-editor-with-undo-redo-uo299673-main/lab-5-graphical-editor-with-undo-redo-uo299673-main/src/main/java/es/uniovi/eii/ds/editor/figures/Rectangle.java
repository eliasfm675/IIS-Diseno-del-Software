package es.uniovi.eii.ds.editor.figures;

import java.io.PrintWriter;

import es.uniovi.eii.ds.editor.core.Figure;
import es.uniovi.eii.ds.editor.geometry.*;

public class Rectangle implements Figure {

    private Point topLeft;
    private int width;
    private int height;

    public Rectangle(Point topLeft, int width, int height) {
        this.topLeft = new Point(topLeft);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(PrintWriter out) {
        out.printf("Rectangle from (%d, %d) to (%d, %d)%n",
                topLeft.x(), topLeft.y(), topLeft.x() + width, topLeft.y() + height);
    }

    @Override
    public boolean contains(int x, int y) {
        return x >= topLeft.x() && x <= topLeft.x() + width &&
               y >= topLeft.y() && y <= topLeft.y() + height;
    }

    @Override
    public void moveBy(int dx, int dy) {
        topLeft.translate(dx, dy);
    }

    //-- Read-only accessors for testing purposes

    public Point topLeft() {
        return new Point(topLeft);
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }
}
