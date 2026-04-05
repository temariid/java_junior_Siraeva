package academy.tochkavhoda.figures.v2;

public abstract class Figure {

    public abstract double getArea();

    public abstract double getPerimeter();

    public abstract boolean isInside(int x, int y);

    public abstract boolean isInside(Point point);

    public abstract void moveRel(int dx, int dy);
}