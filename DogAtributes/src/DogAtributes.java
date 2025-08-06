public class DogAtributes {
    public void bark() {
        System.out.println("Woof woof woof");
    }
    public void eatSomething() {
        System.out.println("Oh i really like to eat it");
    }
    public static void main(String[] args) {
        DogAtributes barking = new DogAtributes();
        DogAtributes Eating = new DogAtributes();
        barking.bark();
        Eating.eatSomething();
    }
}
