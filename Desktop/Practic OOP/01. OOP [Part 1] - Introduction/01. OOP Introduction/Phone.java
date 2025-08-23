public class Phone {
    public String model;
    public double price;
    public double power;
    public double weight;

    public String getModel() {return model;}
    public double getPrice() {return price;}
    public double getPower() {return power;}
    public double getWeight() {return weight;}

    public void setModel(String model) {this.model = model;}
    public void setPrice(double price) {this.price = price;}
    public void setPower(double power) {this.power = power;}
    public void setWeight(double weight) {this.weight =  weight;}

    public Phone(String model, double price, double power, double weight) {
        this.model = model;
        this.price = price;
        this.power = power;
        this.weight = weight;
    }
    public void callMe(String name) {
        System.out.println("Calling " + name + " from " + model);
    }
    public void chargeBattery(double percent) {
        if (percent <= 0) {
            System.out.println("Invalid charge value.");
            return;
        }

        power += percent;
        if (power > 100) {
            power = 100;
            System.out.println("Battery fully charged!");
        } else {
            System.out.println("Battery charged to: " + power + "%");
        }
    }
    public void printInfo() {
        System.out.println("Model: " + model);
        System.out.println("Price: $" + price);
        System.out.println("Power: " + power + "%");
        System.out.println("Weight: " + weight + "kg");
    }


}