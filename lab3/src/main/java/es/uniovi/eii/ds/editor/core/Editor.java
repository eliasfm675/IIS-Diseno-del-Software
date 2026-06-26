package es.uniovi.eii.ds.editor.core;

import es.uniovi.eii.ds.editor.core.figures.tools.CircleTool;
import es.uniovi.eii.ds.editor.core.figures.tools.RectangleTool;
import es.uniovi.eii.ds.editor.core.figures.tools.Tool;
import es.uniovi.eii.ds.editor.core.figures.tools.TriangleTool;

public class Editor {

	private Drawing drawing;
	private Tool tool;
	public Editor() {
		this(new Drawing());
	}
	
	public Editor(Drawing drawing) {
		setDrawing(drawing);
	}

	public void draw() {
		drawing.draw();
	}
	
	//-- Drawing methods
	
	public Drawing drawing() {
		return drawing;
	}
		
	public void setDrawing(Drawing drawing) {
		this.drawing = drawing;
	}
		
    //-- UI methods

	public void toolButtonPressed(String toolName) {
		switch(toolName.toLowerCase()) {
		case "circle": tool = new CircleTool();  break;
		case "triangle": tool = new TriangleTool(); break;
		case "rectangle": tool = new RectangleTool(); break;
		}
	}

	public void mousePressed(int x, int y) {
		tool.mousePressed(x, y);
	}

	public void mouseMoved(int x, int y) {
		tool.mouseMoved(x, y);
	}

	public void mouseReleased(int x, int y) {
		tool.mouseReleased(x, y);
		drawing.addFigure(tool.getFigure());
		
	}
}
