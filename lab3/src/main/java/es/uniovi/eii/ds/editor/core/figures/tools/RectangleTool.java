package es.uniovi.eii.ds.editor.core.figures.tools;

import es.uniovi.eii.ds.editor.core.figures.Coordinate;
import es.uniovi.eii.ds.editor.core.figures.Figure;
import es.uniovi.eii.ds.editor.core.figures.Rectangle;

public class RectangleTool implements Tool {

	private Rectangle figure;
	@Override
	public void mousePressed(int x, int y) {
		figure = new Rectangle(new Coordinate(x,y));

	}

	@Override
	public void mouseMoved(int x, int y) {
		figure.width = Math.abs(x-figure.releasedCoord.getXCoord());
		figure.height = Math.abs(y-figure.releasedCoord.getYCoord());
		figure.releasedCoord = new Coordinate(x+figure.releasedCoord.getXCoord(), y+figure.releasedCoord.getYCoord());	
	}

	@Override
	public void mouseReleased(int x, int y) {
		figure.releasedCoord = new Coordinate(x,y);

	}

	@Override
	public Figure getFigure() {
		return figure;
	}

}
