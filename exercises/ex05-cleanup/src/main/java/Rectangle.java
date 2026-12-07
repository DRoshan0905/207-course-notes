/**
 * Represents a rectangle.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a rectangle.
     *
     * @param w width
     * @param h height
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area of the rectangle.
     *
     * @return area
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the scaling factor
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Determines whether this rectangle is larger than another.
     *
     * @param other the other rectangle
     * @return whether this rectangle has a larger area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}