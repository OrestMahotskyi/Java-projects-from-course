public class Course {
    private String name;
    private int creditHours;
    private String instructor;

    public Course(String name, String instructor, int creditHours) {
        this.name = name;
        this.instructor = instructor;
        this.creditHours = creditHours;
    }

    @Override
    public String toString() {
        return "Course{name = " + name + ", the credit hours = " + creditHours + ", instructor = " + instructor;
    }
}
