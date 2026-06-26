package es.uniovi.eii.ds.editor.core.figures;

public class Circle implements Figure {


	public int radius;
	public Coordinate releasedCoord;
	public Circle( Coordinate releasedCoord) {
		this.releasedCoord = releasedCoord;
	}

	@Override
	public void draw() {
		System.out.print("- Circle: " + releasedCoord + ", radius = " + radius);
	}

}
