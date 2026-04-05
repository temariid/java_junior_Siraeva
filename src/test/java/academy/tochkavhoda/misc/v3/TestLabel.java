package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.figures.v3.Point;
import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestLabel {

    @Test
    void testConstructorWithColor() throws ColorException {
        Label label = new Label(10, 20, "Hello", Color.GREEN);
        assertEquals(10, label.getX());
        assertEquals(20, label.getY());
        assertEquals("Hello", label.getText());
        assertEquals(Color.GREEN, label.getColor());
    }

    @Test
    void testConstructorWithString() throws ColorException {
        Label label = new Label(10, 20, "Hello", "BLUE");
        assertEquals(Color.BLUE, label.getColor());
    }

    @Test
    void testConstructorWithTextAndColor() throws ColorException {
        Label label = new Label("World", Color.RED);
        assertEquals("World", label.getText());
        assertEquals(Color.RED, label.getColor());
    }

    @Test
    void testSetColor() throws ColorException {
        Label label = new Label("Test", Color.RED);
        label.setColor(Color.GREEN);
        assertEquals(Color.GREEN, label.getColor());
    }

    @Test
    void testSetColorFromString() throws ColorException {
        Label label = new Label("Test", Color.RED);
        label.setColor("BLUE");
        assertEquals(Color.BLUE, label.getColor());
    }

    @Test
    void testSetColorNull() {
        Label label = new Label("Test", Color.RED);
        assertThrows(IllegalArgumentException.class, () -> label.setColor((Color) null));
    }

    @Test
    void testMoveRel() throws ColorException {
        Label label = new Label(5, 10, "Move", Color.RED);
        label.moveRel(3, 4);
        assertEquals(8, label.getX());
        assertEquals(14, label.getY());
    }

    @Test
    void testMoveTo() throws ColorException {
        Label label = new Label(1, 1, "Target", Color.RED);
        label.moveTo(50, 100);
        assertEquals(50, label.getX());
        assertEquals(100, label.getY());
    }

    @Test
    void testEquals() throws ColorException {
        Label label1 = new Label(1, 2, "Same", Color.RED);
        Label label2 = new Label(1, 2, "Same", Color.RED);
        Label label3 = new Label(1, 2, "Same", Color.BLUE);
        assertEquals(label1, label2);
        assertNotEquals(label1, label3);
    }
}