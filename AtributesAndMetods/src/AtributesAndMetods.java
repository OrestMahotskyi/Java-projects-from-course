import java.util.Scanner;

public class AtributesAndMetods {
    public void  printInfo(String Title, String Autor) {
        System.out.println("The name of book is: " + Title + " The autor : "+ Autor);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Title of book: ");
        String Title = input.nextLine();
        System.out.println("Enter autor of book: ");
        String Autor = input.nextLine();
        AtributesAndMetods object = new AtributesAndMetods();
        object.printInfo(Title, Autor);
        input.close();
    }

}
