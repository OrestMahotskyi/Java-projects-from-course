public class Student {
    private final long id;
    private final String fullName;
    private final String email;
    private int age;

    public Student(long id, String fullName, String email, int age) {
        this.fullName = fullName;
        this.email = email;
        this.id = id;
        this.age = age;
    }

    public void printStudentData() {
        System.out.println("Full name is:" + fullName);
        System.out.println("Email is:" + email);
        System.out.println("id of student is:" + id);
        System.out.println("Age of student:" + age);
    }
    public int getAge() {return age;}
    public String getFullName() {return fullName;}
    public String getEmail() {return email;}
    public long getId() {return id;}

    public void setAge(int newAge) {
        if(newAge >0 && newAge < 100) {
            age = newAge;
        }
    }
}

