public class Book {
    //✍️ Створи клас Book:
    //поля: title, author, price
    //конструктор з параметрами
    //метод printInfo()
    //метод discountPrice(double percent), який повертає нову ціну
    //протестуй у Book_Main
    private String title;
    private String author;
    private double price;

    public Book() {}
    public void printInfo(String title, String author, double price) {
        System.out.println("the title of book:" + title);
        System.out.println("the author: " + author);
        System.out.println("the price: " + price);
    }
    public void discountPrice(double persent) {
        double newPrice = (persent * price) + price;
        System.out.println(newPrice);
    }

    public static void main(String[] args) {
        Book book = new Book();
        book.printInfo("Alfa Romeo", "Benito musolini", 5000);
        book.discountPrice(0.25);
    }
}
