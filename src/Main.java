//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author firstAuthor = new Author("Александр", "Фет");
        Author secondAuthor = new Author("Лев", "Толстой");

        Book firstBook = new Book("Сияла ночь", firstAuthor, 2000);
        Book secondBook = new Book("Война и мир", secondAuthor, 2001);

        firstBook.setYear(2002);
        System.out.println(firstBook.getYear());
    }
}