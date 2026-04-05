package academy.tochkavhoda.colors.v3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestColor {

    @Test
    void testColorFromStringValid() throws ColorException {
        assertEquals(Color.RED, Color.colorFromString("RED"));
        assertEquals(Color.GREEN, Color.colorFromString("GREEN"));
        assertEquals(Color.BLUE, Color.colorFromString("BLUE"));
        assertEquals(Color.RED, Color.colorFromString("red"));
        assertEquals(Color.GREEN, Color.colorFromString("green"));
        assertEquals(Color.BLUE, Color.colorFromString("blue"));
    }

    @Test
    void testColorFromStringNull() {
        assertThrows(ColorException.class, () -> Color.colorFromString(null));
    }

    @Test
    void testColorFromStringWrong() {
        assertThrows(ColorException.class, () -> Color.colorFromString("YELLOW"));
        assertThrows(ColorException.class, () -> Color.colorFromString(""));
    }
}