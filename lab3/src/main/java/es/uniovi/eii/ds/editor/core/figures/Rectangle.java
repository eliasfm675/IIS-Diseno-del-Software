package es.uniovi.eii.ds.editor.core.figures;

public class Rectangle implements Figure {

	public int width;
	public int height;
	public Coordinate releasedCoord;
	public Rectangle(Coordinate releasedCoord) {
		this.releasedCoord = releasedCoord;
	}

	@Override
	public void draw() {
		System.out.print("- Rectangle: " + releasedCoord + ", width = " + width + ", height = " + height );

	}

}
