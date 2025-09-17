// Rectangle.java
public class Rectangle {
    private double width;
    private double height;
    public Rectangle(double width, double height) {this.width = width;this.height = height;}
    public void setWidth(double width) {this.width = width;}
    public void setHeight(double height) {this.height = height;}
    public double getArea() {
        return width * height;}
    public double getPerimeter() {
        return 2 * (width + height);}
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5, 4);
        System.out.println("The area of the rectangle is " + rect.getArea());
        System.out.println("The perimeter of the rectangle is " + rect.getPerimeter());
        System.out.println();
        // Modify dimensions
        rect.setWidth(8);
        rect.setHeight(7);
        System.out.println("The area of the rectangle is now " + rect.getArea());
        System.out.println("The perimeter of the rectangle is now " + rect.getPerimeter());}}