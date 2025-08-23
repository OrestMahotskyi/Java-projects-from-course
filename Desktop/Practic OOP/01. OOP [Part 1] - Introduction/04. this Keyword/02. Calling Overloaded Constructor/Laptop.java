public class Laptop {
    //🧩 Задача 1: Клас Laptop
    //Створи клас Laptop
    //Параметри: brand, ram, price
    //Три конструктори:
    //Без параметрів (значення за замовчуванням)
    //З параметрами brand, price
    //З усіма параметрами
    //Метод printSpecs()
    private String brand;
    private int ram;
    private double price;
    public void printSpecs(String brand, int ram, double price) {
        System.out.println(brand + " " + price + " " + ram);
    }
    public Laptop() {
        brand = "Macbook";
        ram = 8;
        price = 1250.5;
        printSpecs(brand, ram, price);
    }
    public Laptop(String brand, double price) {
        ram = 8;
        printSpecs(brand, ram, price);
    }
    public Laptop(String brand, int ram, double price) {
        printSpecs(brand, ram, price);
    }
    public static void main(String[] args) {
        Laptop laptop = new Laptop();
        laptop.printSpecs(laptop.brand, laptop.ram, laptop.price);
    }
}
