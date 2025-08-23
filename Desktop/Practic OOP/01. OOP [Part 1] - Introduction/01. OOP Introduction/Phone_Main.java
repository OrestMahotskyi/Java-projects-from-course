public class Phone_Main {
    public static void main(String[] args) {
        Phone myPhone = new Phone("iPhone 15", 1200, 80, 0.5);

        myPhone.printInfo();
        myPhone.callMe("Orest");
        myPhone.chargeBattery(15);
        myPhone.chargeBattery(10);
        myPhone.chargeBattery(100); // перевірка обмеження
    }
}