public class Student {
    //🧩 Задача 2: Клас Student
    //Параметри: name, age, course
    //Створи 2 конструктори:
    //Тільки name, age
    //Повний (name, age, course)
    //Метод printStudentInfo(), який виводить всю інформацію
    private String name;
    private int age;
    private int course;
    public Student() {
        name = "Orest";
        age = 18;
        course = 2;
    }
    public Student(String name, int age) {
        course = 1;
        System.out.println(name + " " + age + " " + course);
    }
    public Student(String name, int age, int course) {
        System.out.println(name + " " + age + " "+ course);
    }
    public void printStudentInfo(String name, int age, int course) {
        System.out.println(name + " " + age + " " + course);
    }

    public static void main(String[] args) {
        Student student = new Student();
        student.printStudentInfo("Orest", 18, 2);
        
    }
}
