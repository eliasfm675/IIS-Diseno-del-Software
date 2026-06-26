package es.uniovi.eii.ds.editor.figures;

import java.io.PrintWriter;

import es.uniovi.eii.ds.editor.core.Figure;
import es.uniovi.eii.ds.editor.geometry.*;

public class Circle implements Figure {

    private Point center;
    private int radius;

    public Circle(Point center, int radius) {
        this.center = center;
        this.radius = radius;
    }

    @Override
    public void draw(PrintWriter out) {
        out.printf("Circle at %s with radius %d%n", center, radius);
    }

    @Override
    public boolean contains(int x, int y) {
        return Math.pow((double) x - center.x(), 2) + Math.pow((double) y - center.y(), 2) <= Math.pow(radius, 2);
    }

    @Override
    public void moveBy(int dx, int dy) {
        center.translate(dx, dy);
    }

    //-- Read-only accessors for testing purposes

    public Point center() {
        return new Point(center);
    }

    public int radius() {
        return radius;
    }
}
