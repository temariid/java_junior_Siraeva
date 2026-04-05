package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.figures.v3.Point;
import academy.tochkavhoda.iface.v3.Colored;
import java.util.Objects;

public class ColoredPoint extends Point implements Colored {
    private Color color;

    public ColoredPoint(int x, int y, Color color) {
        super(x, y);
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
    }

    public ColoredPoint(Color color) {
        this(0, 0, color);
    }

    public ColoredPoint() {
        this(Color.RED);
    }

    public ColoredPoint(int x, int y, String colorString) throws ColorException {
        this(x, y, Color.colorFromString(colorString));
    }

    public ColoredPoint(String colorString) throws ColorException {
        this(0, 0, Color.colorFromString(colorString));
    }

    @Override
    public Color getColor() {
        return color;
    }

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
        if (!super.equals(o)) return false;
        ColoredPoint that = (ColoredPoint) o;
        return color == that.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), color);
    }
}