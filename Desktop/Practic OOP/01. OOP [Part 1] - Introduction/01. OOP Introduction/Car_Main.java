public class Car_Main {
    public static void main(String[] args) {
        Car  myCar = new Car();
        //myCar.color we can't do it because this is private
        myCar.startCar();
        myCar.driveCar();
        myCar.stopCar();
    }
}