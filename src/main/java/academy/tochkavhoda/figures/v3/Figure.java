package academy.tochkavhoda.figures.v3;

import academy.tochkavhoda.iface.v3.HasArea;

public abstract class Figure implements HasArea {

    public abstract double getArea();

    public abstract double getPerimeter();

    public abstract boolean isInside(int x, int y);

    public abstract boolean isInside(Point point);

    public abstract void moveRel(int dx, int dy);

    public abstract void moveTo(int x, int y);

    public abstract void moveTo(Point point);
}