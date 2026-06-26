package es.uniovi.eii.ds.editor.core.figures;

public class Triangle implements Figure {
	public Coordinate coord1;
	public Coordinate coord2;
	public Coordinate coord3;


	public Triangle(Coordinate coord1, Coordinate coord2, Coordinate coord3) {
		this.coord1 = coord1;
		this.coord2 = coord2;
		this.coord3 = coord3;
	}


	@Override
	public void draw() {
		System.out.print("- Triangle: " + coord1 + ", " + coord2 + ", " + coord3);

	}

}
