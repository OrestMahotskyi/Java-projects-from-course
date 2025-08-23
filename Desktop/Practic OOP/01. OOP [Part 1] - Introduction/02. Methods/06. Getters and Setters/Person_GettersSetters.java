public class Person_GettersSetters {
    private String name;
    private int age;

    public String getName() {return name;}
    public void setName(String name) {
        if(name.length() < 3 || name.length()> 25) {
            System.out.println("Error - name should contains at-least 3 and maximum 25 letters");
        } else {
            this.name = name;
        }
    }
    public int getAge() {return age;}
    public void setAge(int age) {
        if(age <= 0 || age > 150) {
            System.out.println("Error - age cannot be less than 1 and greater than 150");
        } else {
            this.age = age;
        }
    }
}
