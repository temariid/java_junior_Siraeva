package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.figures.v3.Point;
import academy.tochkavhoda.iface.v3.Colored;
import academy.tochkavhoda.iface.v3.Movable;
import java.util.Objects;

public class Label implements Colored, Movable {
    private int x;
    private int y;
    private String text;
    private Color color;

    public Label(int x, int y, String text, Color color) {
        this.x = x;
        this.y = y;
        this.text = text;
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
    }

    public Label(String text, Color color) {
        this(0, 0, text, color);
    }

    public Label(Color color) {
        this(0, 0, "", color);
    }

    public Label() {
        this(0, 0, "", Color.RED);
    }

    public Label(int x, int y, String text, String colorString) throws ColorException {
        this(x, y, text, Color.colorFromString(colorString));
    }

    public Label(String text, String colorString) throws ColorException {
        this(0, 0, text, Color.colorFromString(colorString));
    }

    public Label(String colorString) throws ColorException {
        this(0, 0, "", Color.colorFromString(colorString));
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public String getText() { return text; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setText(String text) { this.text = text; }

    @Override
    public void moveTo(int x, int y) { this.x = x; this.y = y; }
    @Override
    public void moveTo(Point point) { moveTo(point.getX(), point.getY()); }
    @Override
    public void moveRel(int dx, int dy) { this.x += dx; this.y += dy; }

    @Override
    public Color getColor() { return color; }

    @Override
    public void setColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
    }

    @Override
    public void setColor(String colorString) throws ColorException {
        setColor(Color.colorFromString(colorString));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Label label = (Label) o;
        return x == label.x && y == label.y &&
                color == label.color &&
                Objects.equals(text, label.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, text, color);
    }
}