public class Student_Static {
    private long id;
    private String fullName;
    private String email;
    private int age;

    private static int studentInstanceCounter = 0;

    public Student_Static(long id, String fullName, String email, int age) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        Student_Static.studentInstanceCounter++;
    }
    public void printAllStudents() {
        System.out.println(studentInstanceCounter);
    }
}
