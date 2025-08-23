public class Car_AccessModifiers {
    private String model;
    private String color;
    private double price;
    private int horsePower;
    private double weightKg;

    public int airbagsCount;

    public Car_AccessModifiers() {
        model = "Volkswagen Golf 5";
        color = "grew";
        price = 5000.50;
        horsePower = 150;
        weightKg = 1500;
        airbagsCount = 6;
    }
    public void start() {
        System.out.println("car started - ready to drive");
    }
    public void stop() {
        System.out.println("applying brakes... car stopped");
    }
    public void drive() {
        System.out.println("driving car");
    }
    public String getModel() {
        return model;
    }
}
