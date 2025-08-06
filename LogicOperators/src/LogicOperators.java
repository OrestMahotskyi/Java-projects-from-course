public class LogicOperators {
    public static void main(String[] args) {
        // && driving licence
        boolean isCarHasGoodCondition = true;
        boolean isOrestHasDrivingLicence = false;
        if((isOrestHasDrivingLicence && isCarHasGoodCondition ) == true) {
            System.out.println("Okey you will go in travel");
        } else {
            System.out.println("I need find my document's or check my car condition");
        }
        System.out.println("===============================");
        //|| go for a walk
        boolean weatherNotRaining = false;
        boolean shopping = false;
        boolean isMeetSomeone = false;
        if((weatherNotRaining || shopping || isMeetSomeone) == true){
            System.out.println("Yes we can go for a walk");
        } else {
            System.out.println("no i'd rather stay home");
        }
        System.out.println("========================");
        //!
        if(!!isOrestHasDrivingLicence != false) {
            System.out.println("oh you have licence");
        } else {
            System.out.println("you must go to driving school");
        }
        //&& || check driver
    }
}
