package es.uniovi.eii.ds.editor.core;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

import es.uniovi.eii.ds.editor.tools.CircleCreationTool;
import es.uniovi.eii.ds.editor.tools.Command;
import es.uniovi.eii.ds.editor.tools.RectangleCreationTool;
import es.uniovi.eii.ds.editor.tools.SelectionTool;
import es.uniovi.eii.ds.editor.tools.TriangleCreationTool;

public class Editor {

    private Drawing drawing = new Drawing();

    private Map<String, Tool> tools = new HashMap<>();
    private Stack<Command> undoStack = new Stack<>();
    private Stack<Command> redoStack = new Stack<>();
    private Tool currentTool;
    private Tool defaultTool;

    private PrintWriter out = new PrintWriter(System.out, true);

    public Editor() {
        createDefaultTool();
        createTools();
    }

    protected void createDefaultTool() {
        currentTool = defaultTool = new SelectionTool(this);
        addTool("selection", defaultTool);
    }

    protected void createTools() {
        addTool("rectangle", new RectangleCreationTool(this));
        addTool("circle", new CircleCreationTool(this));
        addTool("triangle", new TriangleCreationTool(this));
    }

    protected void addTool(String name, Tool tool) {
        tools.put(name, tool);
    }

    public void draw() {
        drawing.draw(out);
        out.println("---");
        out.println("Current tool: " + currentTool.name());
    }

    public void toolDone() {
        currentTool.reset();
        currentTool = defaultTool;
    }

    //-- Drawing methods

    public Drawing drawing() {
        return drawing;
    }

    //-- UI methods

    public void toolButtonPressed(String toolName) {
        currentTool.reset();
        currentTool = tools.get(toolName);
    }

    public void mousePressed(int x, int y) {
        currentTool.clickedOn(x, y);
    }

    public void mouseMoved(int x, int y) {
        currentTool.movedTo(x, y);
    }

    public void mouseReleased(int x, int y) {
        currentTool.releasedOn(x, y);
    }

    //-- Undo / Redo

    public void pushCommand(Command cmd) {
        undoStack.push(cmd);
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            Command cmd = undoStack.pop();
            cmd.undo();
            redoStack.push(cmd);
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            Command cmd = redoStack.pop();
            cmd.redo();
            undoStack.push(cmd);
        }
    }

    //-- Accessors for testing purposes

    Tool currentTool() {
        return currentTool;
    }

    Tool defaultTool() {
        return defaultTool;
    }
}