  public class Car {
    private String model;
    private String color;
    private double price;
    private int horsePower;
    private double weightKg;

    //constructor
      public Car() {
          model = "Volkswagen Golf 5";
          color = "gray";
          price = 6000;
          horsePower = 250;
          weightKg = 1590;
      }
      public void startCar() {
          System.out.println("car started - ready to drive");
          System.out.println("you can see characteristic");
          System.out.println("price " + price);
          System.out.println("model " + model);
          System.out.println("color " + color);
          System.out.println("horse power " + horsePower);
          System.out.println("weight " + weightKg);
      }
      public void stopCar(){
          System.out.println("applying brakes ... car stopped");
      }
      public void driveCar() {
          System.out.println("driving car...");
      }
  }