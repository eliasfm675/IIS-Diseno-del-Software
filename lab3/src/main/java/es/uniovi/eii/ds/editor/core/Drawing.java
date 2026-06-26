package es.uniovi.eii.ds.editor.core;

import java.util.ArrayList;
import java.util.List;

import es.uniovi.eii.ds.editor.core.figures.Figure;

public class Drawing  {
	private List<Figure> figures = new ArrayList<>();
	/*
	public addFigure(...) {
		...
	}
	*/
	public void addFigure(Figure figureToAdd) {
		figures.add(0, figureToAdd);
	}
	public void draw() {
		// Draws the figures in the drawing
		boolean first = true;
		for(Figure figureToDraw: figures) {
			if(first) {
				first=false;
				figureToDraw.draw();
				System.out.println(" (*)");
			}else {
				figureToDraw.draw();
				System.out.println();
			}
			
		}
	}
}
