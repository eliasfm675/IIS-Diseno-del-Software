package es.uniovi.eii.ds.editor.core.figures.tools;

import es.uniovi.eii.ds.editor.core.figures.Circle;
import es.uniovi.eii.ds.editor.core.figures.Coordinate;
import es.uniovi.eii.ds.editor.core.figures.Figure;

public class CircleTool implements Tool {
	private Circle figure;
	@Override
	public void mousePressed(int x, int y) {
		figure = new Circle(new Coordinate(x,y));

	}

	@Override
	public void mouseMoved(int x, int y) {
		figure.radius = Math.abs((x-figure.releasedCoord.getXCoord())/2);
		figure.releasedCoord = new Coordinate(x+figure.releasedCoord.getXCoord(),y+figure.releasedCoord.getYCoord());

	}

	@Override
	public void mouseReleased(int x, int y) {
		figure.releasedCoord = new Coordinate(x, y);

	}

	@Override
	public Figure getFigure() {
		return figure;
	}

}
