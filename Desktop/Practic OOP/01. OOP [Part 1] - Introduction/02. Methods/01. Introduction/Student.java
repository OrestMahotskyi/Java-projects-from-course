public class Student {
    private long id;
    private String fullName;
    private String email;
    private int age;

    public Student() {
        id = 100;
        fullName = "Orest Mahotskyi";
        email = "deregan2007@gmail.com";
        age = 18;
    }
    public void printStudentData() {
        System.out.println("Id of student: " + id);
        System.out.println("Full name of student: " + fullName);
        System.out.println("Email of student: " + email);
        System.out.println("Age of student: " + age);
    }

}
