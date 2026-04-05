package academy.tochkavhoda.misc.v2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestColoredRectangle {

    @Test
    void testConstructorAndGetters() {
        ColoredRectangle rect = new ColoredRectangle(10, 20, 100, 50, 3);
        assertEquals(10, rect.getX());
        assertEquals(20, rect.getY());
        assertEquals(100, rect.getWidth());
        assertEquals(50, rect.getHeight());
        assertEquals(3, rect.getColor());
    }

    @Test
    void testSetColor() {
        ColoredRectangle rect = new ColoredRectangle(100, 50, 1);
        rect.setColor(5);
        assertEquals(5, rect.getColor());
    }

    @Test
    void testMoveRel() {
        ColoredRectangle rect = new ColoredRectangle(10, 20, 100, 50, 3);
        rect.moveRel(5, 10);
        assertEquals(15, rect.getX());
        assertEquals(30, rect.getY());
    }

    @Test
    void testMoveTo() {
        ColoredRectangle rect = new ColoredRectangle(10, 20, 100, 50, 3);
        rect.moveTo(100, 200);
        assertEquals(100, rect.getX());
        assertEquals(200, rect.getY());
    }

    @Test
    void testGetArea() {
        ColoredRectangle rect = new ColoredRectangle(10, 20, 100, 50, 3);
        assertEquals(5000, rect.getArea(), 0.001);
    }

    @Test
    void testEquals() {
        ColoredRectangle rect1 = new ColoredRectangle(10, 20, 100, 50, 3);
        ColoredRectangle rect2 = new ColoredRectangle(10, 20, 100, 50, 3);
        ColoredRectangle rect3 = new ColoredRectangle(10, 20, 100, 50, 4);
        assertEquals(rect1, rect2);
        assertNotEquals(rect1, rect3);
    }
}