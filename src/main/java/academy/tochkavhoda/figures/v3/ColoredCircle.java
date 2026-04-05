package academy.tochkavhoda.figures.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.colors.v3.ColorErrorCode;
import academy.tochkavhoda.iface.v3.ColoredWithException;

public class ColoredCircle extends Circle implements ColoredWithException {
    private Color color;

    public ColoredCircle(Point center, int radius, Color color) throws ColorException {
        super(center, radius);
        if (color == null) {
            throw new ColorException(ColorErrorCode.NULL_COLOR);
        }
        this.color = color;
    }

    public ColoredCircle(int xCenter, int yCenter, int radius, Color color) throws ColorException {
        this(new Point(xCenter, yCenter), radius, color);
    }

    public ColoredCircle(int radius, Color color) throws ColorException {
        this(new Point(0, 0), radius, color);
    }

    public ColoredCircle(Color color) throws ColorException {
        this(new Point(0, 0), 1, color);
    }

    public ColoredCircle() throws ColorException {
        this(Color.RED);
    }

    public ColoredCircle(Point center, int radius, String colorString) throws ColorException {
        this(center, radius, Color.colorFromString(colorString));
    }

    public ColoredCircle(int xCenter, int yCenter, int radius, String colorString) throws ColorException {
        this(new Point(xCenter, yCenter), radius, Color.colorFromString(colorString));
    }

    public ColoredCircle(int radius, String colorString) throws ColorException {
        this(new Point(0, 0), radius, Color.colorFromString(colorString));
    }

    public ColoredCircle(String colorString) throws ColorException {
        this(Color.colorFromString(colorString));
    }

    @Override
    public Color getColor() {
        return color;
    }

    @Override
    public void setColor(Color color) throws ColorException {
        if (color == null) {
            throw new ColorException(ColorErrorCode.NULL_COLOR);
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
        ColoredCircle that = (ColoredCircle) o;
        return color == that.color;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), color);
    }
}