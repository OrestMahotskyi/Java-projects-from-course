public class RectangleFields {
    private double lenght;
    private double width;

    public RectangleFields() {
        this.lenght = 15;
        this.width = 10;
    }
    public double calculateArea() {
        double area = this.lenght * this.width;
        return area;
    }
    public double calculateParameter() {
        double perimeter = 2*(this.lenght + this.width);
        return perimeter;
    }
}
