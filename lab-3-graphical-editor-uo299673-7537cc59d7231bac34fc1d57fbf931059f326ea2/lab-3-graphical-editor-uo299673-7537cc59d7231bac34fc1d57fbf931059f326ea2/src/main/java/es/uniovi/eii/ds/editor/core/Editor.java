package es.uniovi.eii.ds.editor.core;

import java.util.HashMap;
import java.util.Map;

import es.uniovi.eii.ds.editor.core.model.CircleTool;
import es.uniovi.eii.ds.editor.core.model.RectangleTool;
import es.uniovi.eii.ds.editor.core.model.SelectionTool;
import es.uniovi.eii.ds.editor.core.model.Tool;
import es.uniovi.eii.ds.editor.core.model.TriangleTool;

public class Editor {

	private Drawing drawing;
	private Tool tool;
	private Map<String, Tool> tools = new HashMap<String, Tool>();
	
	public Editor() {
		this(new Drawing());
		setDefaultTool();
		createTools();
	}
	private void createTools() {
		tools.put("selection", new SelectionTool());
		tools.put("rectangle", new RectangleTool());
		tools.put("circle", new CircleTool());
		tools.put("triangle", new TriangleTool());
	}
	private void setDefaultTool() {
		tool = new SelectionTool();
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
		tool = tools.get(toolName);
	}

	public void mousePressed(int x, int y) {
		tool.click(x, y);
	}

	public void mouseMoved(int x, int y) {
		tool.move(x, y);
	}

	public void mouseReleased(int x, int y) {
		tool.release(x, y);
		setDefaultTool();
	}
}
