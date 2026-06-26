package es.uniovi.eii.ds.editor.core;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.*;

import es.uniovi.eii.ds.editor.figures.*;
import es.uniovi.eii.ds.editor.geometry.Point;
import es.uniovi.eii.ds.editor.tools.SelectionTool;

class EditorTest {

    private static final String SELECTION = "selection";
    private static final String RECTANGLE = "rectangle";
    private static final String CIRCLE = "circle";
    private static final String TRIANGLE = "triangle";

    private Editor editor;

    @BeforeEach
    void setUp() {
        editor = new Editor();
    }

    @Test
    void testDrawing() {
        assertNotNull(editor.drawing());
    }

    @Test
    void testDefaultTool() {
        assertNotNull(editor.defaultTool());
        assertTrue(editor.defaultTool() instanceof SelectionTool);
    }

    private List<Figure> figures() {
        return editor.drawing().figures();
    }

    @Test
    void testCreateRectangle() {
        editor.toolButtonPressed(RECTANGLE);
        editor.mousePressed(100, 100);
        // No figure has been created yet
        assertTrue(figures().isEmpty());  
        editor.mouseReleased(300, 200);
        // After releasing the mouse, a rectangle must have been created
        assertEquals(1, figures().size());
        Rectangle rectangle = (Rectangle) figures().getFirst();
        assertEquals(new Point(100, 100), rectangle.topLeft());
        assertEquals(200, rectangle.width());
        assertEquals(100, rectangle.height());
        // Now the default tool is active
        assertTrue(editor.currentTool() == editor.defaultTool());
    }

    @Test
    void testCancelRectangleCreation() {
        editor.toolButtonPressed(RECTANGLE);
        editor.mousePressed(100, 100);
        // Now the user selects another tool
        editor.toolButtonPressed(CIRCLE);
        // And comes back to the rectangle tool
        editor.toolButtonPressed(RECTANGLE);
        editor.mouseReleased(100, 100);
        // No rectangle has been created
        assertTrue(figures().isEmpty()); 
    }

    @Test
    void testCreateCircle() {
        editor.toolButtonPressed(CIRCLE);
        editor.mousePressed(400, 400);
        // No figure has been created yet
        assertTrue(figures().isEmpty());          
        editor.mouseReleased(600, 600);
        // After releasing the mouse, a circle must have been created
        assertEquals(1, figures().size());
        Circle circle = (Circle) figures().getFirst();
        assertEquals(new Point(500, 500), circle.center());
        assertEquals(100, circle.radius());
        // Now the default tool is active
        assertTrue(editor.currentTool() == editor.defaultTool());
    }

    @Test
    void testCreateCircleInRectangularArea() {
        editor.toolButtonPressed(CIRCLE);
        editor.mousePressed(400, 400);
        editor.mouseReleased(700, 600);
        
        // If it is not a square, but a rectangular area, the circle must be
        // the largest one that fits in the rectangle (that is, the minimum
        // of the width and height will be used as the diameter), and it must
        // be centered in the middle, both horizontally and vertically. 

        Figure figure = editor.drawing().findFigureAt(550, 500);
        assertTrue(figure instanceof Circle);
        Circle circle = (Circle) figure;
        assertEquals(new Point(550, 500), circle.center());
        assertEquals(100, circle.radius());
    }

    @Test
    void testCancelCircleCreation() {
        editor.toolButtonPressed(CIRCLE);
        editor.mousePressed(400, 400);
        // Now the user selects another tool
        editor.toolButtonPressed(RECTANGLE);
        // And comes back to the circle tool
        editor.toolButtonPressed(CIRCLE);
        editor.mouseReleased(600, 600);
        // No circle has been created
        assertTrue(figures().isEmpty());
    }

    @Test
    void testCreateTriangle() {
        editor.toolButtonPressed(TRIANGLE);
        editor.mousePressed(2, 1);
        editor.mousePressed(1, 2);
        // No figure has been created yet
        assertTrue(figures().isEmpty());  
        editor.mousePressed(3, 2);
        // After the third click, a triangle must have been created
        assertEquals(1, figures().size());
        Triangle triangle = (Triangle) figures().getFirst();
        assertEquals(new Point(2, 1), triangle.vertices()[0]);
        assertEquals(new Point(1, 2), triangle.vertices()[1]);
        assertEquals(new Point(3, 2), triangle.vertices()[2]);
        // Now the default tool is active
        assertTrue(editor.currentTool() == editor.defaultTool());
    }

    @Test
    void testCancelTriangleCreation() {
        editor.toolButtonPressed(TRIANGLE);
        editor.mousePressed(2, 1);
        editor.mousePressed(1, 2);
        // Now the user selects another tool
        editor.toolButtonPressed(RECTANGLE);
        // And comes back to the triangle tool
        editor.toolButtonPressed(TRIANGLE);
        editor.mousePressed(3, 2); // Now it is the first click!
        assertTrue(figures().isEmpty()); // No triangle has been created
        // Other two clicks
        editor.mousePressed(1, 2);
        editor.mousePressed(3, 2);
        // Now a triangle must have been created
        assertEquals(1, figures().size());
        Triangle triangle = (Triangle) figures().getFirst();
        assertEquals(new Point(3, 2), triangle.vertices()[0]);
        assertEquals(new Point(1, 2), triangle.vertices()[1]);
        assertEquals(new Point(3, 2), triangle.vertices()[2]);
    }

    @Test
    void testOverlapingFigures() {
        createRectangle(100, 100, 200, 100);
        Rectangle r1 = (Rectangle) editor.drawing().findFigureAt(160, 140);
        createCircle(200, 150, 80);
        // The last one added is the one that must be selected
        Figure figure = editor.drawing().findFigureAt(160, 140);
        assertTrue(figure instanceof Circle);
        // To make sure, let's move the circle and check its new position
        editor.toolButtonPressed(SELECTION);
        editor.mousePressed(160, 140);
        editor.mouseReleased(220, 240);
        Circle circle = (Circle) figure;
        assertEquals(new Point(260, 250), circle.center());
        // Now, if we click in the same point, the rectangle must be selected
        figure = editor.drawing().findFigureAt(160, 140);
        assertEquals(r1, figure);
    }

    @Test
    void testReleaseWithoutClick() {
        editor.mouseReleased(150, 150);
        // No figure has been created
        assertTrue(figures().isEmpty());
        // Now, selection tool should be active
        assertTrue(editor.currentTool() == editor.defaultTool());
        assertTrue(editor.currentTool() instanceof SelectionTool);
    }
    
    private void createRectangle(int x, int y, int width, int height) {
        editor.toolButtonPressed(RECTANGLE);
        editor.mousePressed(x, y);
        editor.mouseReleased(x + width, y + height);
    }

    private void createCircle(int centerX, int centerY, int radius) {
        editor.toolButtonPressed(CIRCLE);
        editor.mousePressed(centerX - radius, centerY - radius);
        editor.mouseReleased(centerX + radius, centerY + radius);
    }
}
