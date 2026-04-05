package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.figures.v3.Point;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestColoredLine {

    @Test
    void testConstructorWithColor() throws ColorException {
        Point start = new Point(1, 2);
        Point end = new Point(5, 6);
        ColoredLine line = new ColoredLine(start, end, Color.GREEN);

        assertEquals(1, line.getStart().getX());
        assertEquals(2, line.getStart().getY());
        assertEquals(5, line.getEnd().getX());
        assertEquals(6, line.getEnd().getY());
        assertEquals(Color.GREEN, line.getColor());
    }

    @Test
    void testConstructorWithString() throws ColorException {
        ColoredLine line = new ColoredLine(1, 2, 5, 6, "BLUE");
        assertEquals(Color.BLUE, line.getColor());
    }

    @Test
    void testConstructorWithStringThrowsException() {
        assertThrows(ColorException.class, () -> new ColoredLine("YELLOW"));
        assertThrows(ColorException.class, () -> new ColoredLine((String) null));
    }

    @Test
    void testSetColorFromString() throws ColorException {
        ColoredLine line = new ColoredLine(Color.RED);
        line.setColor("GREEN");
        assertEquals(Color.GREEN, line.getColor());
    }

    @Test
    void testSetColorFromStringThrowsException() {
        ColoredLine line = new ColoredLine(Color.RED);
        assertThrows(ColorException.class, () -> line.setColor("YELLOW"));
        assertThrows(ColorException.class, () -> line.setColor((String) null));
    }

    @Test
    void testSetColorNull() {
        ColoredLine line = new ColoredLine(Color.RED);
        assertThrows(IllegalArgumentException.class, () -> line.setColor((Color) null));
    }

    @Test
    void testConstructorNullColor() {
        assertThrows(IllegalArgumentException.class, () -> new ColoredLine(new Point(0, 0), new Point(1, 1), (Color) null));
    }

    @Test
    void testGetLength() {
        ColoredLine line = new ColoredLine(0, 0, 3, 4, Color.RED);
        assertEquals(5.0, line.getLength(), 0.001);
    }

    @Test
    void testEquals() {
        ColoredLine line1 = new ColoredLine(1, 2, 5, 6, Color.RED);
        ColoredLine line2 = new ColoredLine(1, 2, 5, 6, Color.RED);
        ColoredLine line3 = new ColoredLine(1, 2, 5, 6, Color.BLUE);
        assertEquals(line1, line2);
        assertNotEquals(line1, line3);
    }

    @Test
    void testMoveRel() throws ColorException {
        ColoredLine line = new ColoredLine(1, 2, 5, 6, Color.RED);
        line.moveRel(10, 20);
        assertEquals(11, line.getStart().getX());
        assertEquals(22, line.getStart().getY());
        assertEquals(15, line.getEnd().getX());
        assertEquals(26, line.getEnd().getY());
    }

    @Test
    void testMoveTo() throws ColorException {
        ColoredLine line = new ColoredLine(1, 2, 5, 6, Color.RED);
        line.moveTo(10, 20);
        assertEquals(10, line.getStart().getX());
        assertEquals(20, line.getStart().getY());
        assertEquals(14, line.getEnd().getX());
        assertEquals(24, line.getEnd().getY());
    }
}