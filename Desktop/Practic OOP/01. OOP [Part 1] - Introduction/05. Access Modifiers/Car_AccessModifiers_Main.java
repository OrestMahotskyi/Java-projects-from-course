public class Car_AccessModifiers_Main {
    public static void main(String[] args) {
        Car_AccessModifiers myCar = new Car_AccessModifiers();
        System.out.println(myCar);
        String carModel = myCar.getModel();
        System.out.println("Model: " + carModel);
        System.out.println("No of air bags: " + myCar.airbagsCount);
    }
}
