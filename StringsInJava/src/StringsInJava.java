public class StringsInJava {
    public static void main(String[] args) {
        String sayYourName = "      Orest's         ";
        System.out.println(sayYourName.length());
        String correctName = sayYourName.strip();
        System.out.println(correctName);
        boolean ifNameIsNone = correctName.isBlank();
        System.out.println(ifNameIsNone);
        String upperName = correctName.toUpperCase();
        System.out.println(upperName);
        String lowerName = correctName.toLowerCase();
        System.out.println(lowerName);
        String girlName = "Anastasia";
        System.out.println(correctName.equals(girlName));

        //special symbols

        String sayHelloWorld = "Hello\tWorld";
        String sayHelloWorldAgain = "Hello\nWorld";
        String sayMyName = "\" Walter\tWhite\"";
        System.out.println(sayHelloWorld);
        System.out.println(sayHelloWorldAgain);
        System.out.println(sayMyName);
        String deshHelloWorld = "Hello \\ world";
        System.out.println(deshHelloWorld);

    }
}
