package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.figures.v3.Point;
import academy.tochkavhoda.misc.v2.ColoredPoint;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestColoredPoint {

    @Test
    void testConstructorAndGetters() {
        academy.tochkavhoda.misc.v2.ColoredPoint point = new academy.tochkavhoda.misc.v2.ColoredPoint(5, 10, 3);
        assertEquals(5, point.getX());
        assertEquals(10, point.getY());
        assertEquals(3, point.getColor());
    }

    @Test
    void testSetColor() {
        academy.tochkavhoda.misc.v2.ColoredPoint point = new academy.tochkavhoda.misc.v2.ColoredPoint(1);
        point.setColor(5);
        assertEquals(5, point.getColor());
    }

    @Test
    void testMoveTo() {
        academy.tochkavhoda.misc.v2.ColoredPoint point = new academy.tochkavhoda.misc.v2.ColoredPoint(1, 2, 3);
        point.moveTo(10, 20);
        assertEquals(10, point.getX());
        assertEquals(20, point.getY());
    }

    @Test
    void testEquals() {
        academy.tochkavhoda.misc.v2.ColoredPoint p1 = new academy.tochkavhoda.misc.v2.ColoredPoint(1, 2, 3);
        academy.tochkavhoda.misc.v2.ColoredPoint p2 = new academy.tochkavhoda.misc.v2.ColoredPoint(1, 2, 3);
        academy.tochkavhoda.misc.v2.ColoredPoint p3 = new ColoredPoint(1, 2, 4);
        assertEquals(p1, p2);
        assertNotEquals(p1, p3);
    }
}