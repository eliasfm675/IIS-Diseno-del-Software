package es.uniovi.eii.ds.editor.core;

import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.List;

public class Drawing  {

	private List<Figure> figures = new LinkedList<>();
	
	public void addFigure(Figure figure) {
		figures.addFirst(figure);
	}

	public void draw(PrintWriter out) {
		for (Figure figure : figures) {
			figure.draw(out);
		}
	}

	public Figure findFigureAt(int x, int y) {
		for (Figure figure : figures) {
			if (figure.contains(x, y)) {
				return figure;
			}
		}
		return null;
	}

	public List<Figure> figures() {
		return List.copyOf(figures);
	}
	public void removeFigure(Figure figure) {
	    figures.remove(figure);
	}

}
