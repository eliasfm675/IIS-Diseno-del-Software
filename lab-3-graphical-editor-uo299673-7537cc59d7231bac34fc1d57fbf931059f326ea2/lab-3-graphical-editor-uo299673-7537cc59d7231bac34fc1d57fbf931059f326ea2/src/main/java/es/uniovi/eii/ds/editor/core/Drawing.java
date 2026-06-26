package es.uniovi.eii.ds.editor.core;

import java.util.ArrayList;
import java.util.List;

import es.uniovi.eii.ds.editor.core.model.Figure;

public class Drawing  {
	
	private List<Figure> figures = new ArrayList<Figure>();
	
	public void addFigure(Figure figure) {
		figures.add(figure);
	}
	

	public void draw() {
		// Draws the figures in the drawing
		figures.stream().forEach(f -> f.draw());
	}
}
