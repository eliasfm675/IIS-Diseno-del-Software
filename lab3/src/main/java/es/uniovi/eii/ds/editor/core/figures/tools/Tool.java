package es.uniovi.eii.ds.editor.core.figures.tools;

import es.uniovi.eii.ds.editor.core.figures.Figure;

public interface Tool {
	public void mousePressed(int x, int y);

	public void mouseMoved(int x, int y);

	public void mouseReleased(int x, int y);
	
	public Figure getFigure();

}
