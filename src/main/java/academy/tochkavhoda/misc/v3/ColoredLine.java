package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.figures.v3.Point;
import academy.tochkavhoda.iface.v3.Colored;
import academy.tochkavhoda.iface.v3.Movable;
import java.util.Objects;

public class ColoredLine implements Movable, Colored {
    private Point start;
    private Point end;
    private Color color;

    public ColoredLine(Point start, Point end, Color color) {
        this.start = new Point(start.getX(), start.getY());
        this.end = new Point(end.getX(), end.getY());
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
    }

    public ColoredLine(int x1, int y1, int x2, int y2, Color color) {
        this(new Point(x1, y1), new Point(x2, y2), color);
    }

    public ColoredLine(Color color) {
        this(new Point(0, 0), new Point(1, 1), color);
    }

    public ColoredLine() {
        this(Color.RED);
    }

    public ColoredLine(Point start, Point end, String colorString) throws ColorException {
        this(start, end, Color.colorFromString(colorString));
    }

    public ColoredLine(int x1, int y1, int x2, int y2, String colorString) throws ColorException {
        this(new Point(x1, y1), new Point(x2, y2), Color.colorFromString(colorString));
    }

    public ColoredLine(String colorString) throws ColorException {
        this(Color.colorFromString(colorString));
    }

    public Point getStart() { return new Point(start.getX(), start.getY()); }
    public Point getEnd() { return new Point(end.getX(), end.getY()); }
    public void setStart(Point start) { this.start = new Point(start.getX(), start.getY()); }
    public void setEnd(Point end) { this.end = new Point(end.getX(), end.getY()); }
    public double getLength() {
        int dx = end.getX() - start.getX();
        int dy = end.getY() - start.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public void moveTo(int x, int y) {
        int dx = x - start.getX();
        int dy = y - start.getY();
        moveRel(dx, dy);
    }
    @Override
    public void moveTo(Point point) { moveTo(point.getX(), point.getY()); }
    @Override
    public void moveRel(int dx, int dy) {
        start = new Point(start.getX() + dx, start.getY() + dy);
        end = new Point(end.getX() + dx, end.getY() + dy);
    }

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
        ColoredLine that = (ColoredLine) o;
        return Objects.equals(start, that.start) &&
                Objects.equals(end, that.end) &&
                color == that.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end, color);
    }
}