/** A rectangle shape. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Get the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the scalar in which the rectangle is multiplied by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Determine if the rectangle is larger than another.
   *
   * @param other the other rectangle to compare to
   * @return True if it is larger than the other, False otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
