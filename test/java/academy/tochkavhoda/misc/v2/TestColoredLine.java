package academy.tochkavhoda.misc.v2;

import academy.tochkavhoda.figures.v2.Point;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestColoredLine {

    @Test
    void testConstructorAndGetters() {
        Point start = new Point(1, 2);
        Point end = new Point(5, 6);
        ColoredLine line = new ColoredLine(start, end, 3);

        assertEquals(1, line.getStart().getX());
        assertEquals(2, line.getStart().getY());
        assertEquals(5, line.getEnd().getX());
        assertEquals(6, line.getEnd().getY());
        assertEquals(3, line.getColor());
    }

    @Test
    void testSetColor() {
        ColoredLine line = new ColoredLine(0, 0, 10, 10, 1);
        line.setColor(5);
        assertEquals(5, line.getColor());
    }

    @Test
    void testMoveRel() {
        ColoredLine line = new ColoredLine(1, 2, 5, 6, 3);
        line.moveRel(10, 20);

        assertEquals(11, line.getStart().getX());
        assertEquals(22, line.getStart().getY());
        assertEquals(15, line.getEnd().getX());
        assertEquals(26, line.getEnd().getY());
    }

    @Test
    void testMoveTo() {
        ColoredLine line = new ColoredLine(1, 2, 5, 6, 3);
        line.moveTo(10, 20);

        assertEquals(10, line.getStart().getX());
        assertEquals(20, line.getStart().getY());
        assertEquals(14, line.getEnd().getX());
        assertEquals(24, line.getEnd().getY());
    }

    @Test
    void testEquals() {
        ColoredLine line1 = new ColoredLine(1, 2, 5, 6, 3);
        ColoredLine line2 = new ColoredLine(1, 2, 5, 6, 3);
        ColoredLine line3 = new ColoredLine(1, 2, 5, 6, 4);

        assertEquals(line1, line2);
        assertNotEquals(line1, line3);
    }
}