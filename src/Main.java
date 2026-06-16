public class Main {
    public static void main(String[] args) {
        Author firstAuthor = new Author("Лев", "Толстой");
        Author secondAuthor = new Author("Александр", "Пушкин");

        Book firstBook = new Book("Анна Каренина", firstAuthor, 1878);
        Book secondBook = new Book("Капитанская дочка", secondAuthor, 1836);

        firstBook.setPublicationYear(1874);
    }
}