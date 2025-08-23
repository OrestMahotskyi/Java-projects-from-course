public class Rectangle_ConstrCall {
    private double width;
    private double lenght;

    public Rectangle_ConstrCall() {
        this(10, 15);
    }
    public Rectangle_ConstrCall(double lenght, double width) {
        this.lenght = lenght;
        this.width = width;
    }
    public double calculateArea() {
        double area = this.lenght * this.width;
        return area;
    }
    public double calculatePerimeter() {
        double perimeter = 2* (this.width + this.lenght);
        return perimeter;
    }

}
