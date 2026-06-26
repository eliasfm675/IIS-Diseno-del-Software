package es.uniovi.eii.ds.editor.core.figures.tools;

import es.uniovi.eii.ds.editor.core.figures.Coordinate;
import es.uniovi.eii.ds.editor.core.figures.Figure;
import es.uniovi.eii.ds.editor.core.figures.Triangle;

public class TriangleTool implements Tool {
	private Triangle figure = new Triangle(null, null, null);
	@Override
	public void mousePressed(int x, int y) {
		if(figure.coord1 == null) {
			figure.coord1 = new Coordinate(x, y);
		}else if(figure.coord2 == null) {
			figure.coord2 = new Coordinate(x, y);
		}else if(figure.coord3 == null) {
			figure.coord3 = new Coordinate(x, y);
		}else {
			figure.coord1 = new Coordinate(x, y);
			figure.coord2 = null;
			figure.coord3 = null;
		}

	}

	@Override
	public void mouseMoved(int x, int y) {
		figure.coord1 = new Coordinate(figure.coord1.getXCoord()+x, figure.coord1.getYCoord()+y);
		figure.coord2 = new Coordinate(figure.coord2.getXCoord()+x, figure.coord2.getYCoord()+y);
		figure.coord3 = new Coordinate(figure.coord3.getXCoord()+x, figure.coord3.getYCoord()+y);
	}

	@Override
	public void mouseReleased(int x, int y) {
		figure.coord1 = new Coordinate(x, y);
		figure.coord2 = new Coordinate(x, y);
		figure.coord3 = new Coordinate(x, y);

	}

	@Override
	public Figure getFigure() {
		return figure;
	}

}
