package es.uniovi.eii.ds.editor.core.figures;

public class Coordinate {
	private int x;
	private int y;
	public Coordinate(int x, int y) {
		this.x = x;
		this.y = y;
	}
	public int getXCoord() {
		return x;
	}
	public int getYCoord() {
		return y;
	}
	@Override
	public String toString() {
		return String.format("(%d, %d)", x,y);
	}
}
