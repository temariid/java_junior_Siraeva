package academy.tochkavhoda.misc.v2;

import academy.tochkavhoda.iface.v2.Colored;
import academy.tochkavhoda.iface.v2.Movable;
import java.util.Objects;

public class Label implements Colored, Movable {
    private int x;
    private int y;
    private String text;
    private int color;

    public Label(int x, int y, String text, int color) {
        this.x = x;
        this.y = y;
        this.text = text;
        this.color = color;
    }

    public Label(String text, int color) {
        this(0, 0, text, color);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public String getText() { return text; }

    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setText(String text) { this.text = text; }

    @Override
    public int getColor() { return color; }

    @Override
    public void setColor(int color) { this.color = color; }

    @Override
    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void moveRel(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Label label = (Label) o;
        return x == label.x && y == label.y && color == label.color && Objects.equals(text, label.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, text, color);
    }
}