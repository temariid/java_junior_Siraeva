package academy.tochkavhoda.misc.v2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestLabel {

    @Test
    void testConstructorWithAllParams() {
        Label label = new Label(10, 20, "Hello", 3);
        assertEquals(10, label.getX());
        assertEquals(20, label.getY());
        assertEquals("Hello", label.getText());
        assertEquals(3, label.getColor());
    }

    @Test
    void testConstructorWithTextAndColorOnly() {
        Label label = new Label("World", 5);
        assertEquals(0, label.getX());
        assertEquals(0, label.getY());
        assertEquals("World", label.getText());
        assertEquals(5, label.getColor());
    }

    @Test
    void testSetters() {
        Label label = new Label("Test", 1);
        label.setX(100);
        label.setY(200);
        label.setText("New Text");
        label.setColor(7);

        assertEquals(100, label.getX());
        assertEquals(200, label.getY());
        assertEquals("New Text", label.getText());
        assertEquals(7, label.getColor());
    }

    @Test
    void testSetColor() {
        Label label = new Label("Color Test", 1);
        label.setColor(10);
        assertEquals(10, label.getColor());
    }

    @Test
    void testMoveRel() {
        Label label = new Label(5, 10, "Move", 2);
        label.moveRel(3, 4);
        assertEquals(8, label.getX());
        assertEquals(14, label.getY());
    }

    @Test
    void testMoveTo() {
        Label label = new Label(1, 1, "Target", 2);
        label.moveTo(50, 100);
        assertEquals(50, label.getX());
        assertEquals(100, label.getY());
    }

    @Test
    void testEqualsSameObject() {
        Label label1 = new Label(1, 2, "Same", 3);
        assertEquals(label1, label1);
    }

    @Test
    void testEqualsDifferentObjectsSameValues() {
        Label label1 = new Label(1, 2, "Equal", 3);
        Label label2 = new Label(1, 2, "Equal", 3);
        assertEquals(label1, label2);
    }

    @Test
    void testEqualsDifferentColor() {
        Label label1 = new Label(1, 2, "Test", 3);
        Label label2 = new Label(1, 2, "Test", 4);
        assertNotEquals(label1, label2);
    }

    @Test
    void testEqualsDifferentText() {
        Label label1 = new Label(1, 2, "Text1", 3);
        Label label2 = new Label(1, 2, "Text2", 3);
        assertNotEquals(label1, label2);
    }

    @Test
    void testEqualsDifferentPosition() {
        Label label1 = new Label(1, 2, "Same", 3);
        Label label2 = new Label(5, 10, "Same", 3);
        assertNotEquals(label1, label2);
    }

    @Test
    void testHashCodeConsistency() {
        Label label1 = new Label(1, 2, "Hash", 3);
        Label label2 = new Label(1, 2, "Hash", 3);
        assertEquals(label1.hashCode(), label2.hashCode());
    }

    @Test
    void testNullText() {
        Label label = new Label(0, 0, null, 1);
        assertNull(label.getText());
    }

    @Test
    void testEmptyText() {
        Label label = new Label(0, 0, "", 1);
        assertEquals("", label.getText());
    }

    @Test
    void testNegativeCoordinates() {
        Label label = new Label(-10, -20, "Negative", 5);
        assertEquals(-10, label.getX());
        assertEquals(-20, label.getY());
    }
}