package es.uniovi.eii.ds.editor.geometry;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class BoundsTest {

    private Bounds bounds;
    private Point start; // (8, 6)

    @BeforeEach
    void setUp() {
        start = new Point(8, 6);
        bounds = new Bounds(8, 6);
    }

    @Test
    void testInitialDimensions() {
        assertEquals(start, bounds.topLeft());
        assertEquals(0, bounds.width());
        assertEquals(0, bounds.height());
    }

    @Test
    void testResizeRightUpwards() {
        bounds.resizeTo(12, 3);
        assertEquals(new Point(8, 3), bounds.topLeft());
        testDimensions(4, 3);
    }


    @Test
    void testResizeLeftUpwards() {
        bounds.resizeTo(4, 3);
        assertEquals(new Point(4, 3), bounds.topLeft());
        testDimensions(4, 3);
    }

    @Test
    void testResizeLeftDownwards() {
        bounds.resizeTo(4, 9);
        assertEquals(new Point(4, 6), bounds.topLeft());
        testDimensions(4, 3);
    }

    @Test
    void testResizeRightDownwards() {
        bounds.resizeTo(12, 9);
        assertEquals(start, bounds.topLeft());
        testDimensions(4, 3);
    }

    private void testDimensions(int width, int height) {
        assertEquals(width, bounds.width());
        assertEquals(height, bounds.height());
    }
}
