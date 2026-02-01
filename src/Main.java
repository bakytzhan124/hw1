import java.util.ArrayList;
import java.util.List;

class Book {
    private String title;
    private String author;
    private String isbn;
    private int copies;

    public Book(String title, String author, String isbn, int copies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copies = copies;
    }

    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public boolean removeCopy() { if(copies>0){copies--;return true;} return false; }
    public void returnCopy() { copies++; }
    @Override
    public String toString() { return title + " by " + author + " (ISBN: " + isbn + ", Copies: " + copies + ")"; }
}

class Reader {
    private String name;
    private int id;
    public Reader(String name, int id) { this.name = name; this.id = id; }
    public String getName() { return name; }
    public int getId() { return id; }
    @Override
    public String toString() { return name + " (ID: " + id + ")"; }
}

class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public void addBook(Book book) { books.add(book); System.out.println("Добавлена книга: " + book); }
    public void removeBook(String isbn) { books.removeIf(b -> b.getIsbn().equals(isbn)); System.out.println("Книга с ISBN " + isbn + " удалена из библиотеки."); }
    public void registerReader(Reader reader) { readers.add(reader); System.out.println("Зарегистрирован читатель: " + reader); }
    public void removeReader(int id) { readers.removeIf(r -> r.getId() == id); System.out.println("Читатель с ID " + id + " удален."); }

    public void issueBook(String isbn, int readerId) {
        Book book = books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
        Reader reader = readers.stream().filter(r -> r.getId()==readerId).findFirst().orElse(null);
        if(book==null) System.out.println("Книга с ISBN " + isbn + " не найдена.");
        else if(reader==null) System.out.println("Читатель с ID " + readerId + " не зарегистрирован.");
        else if(book.removeCopy()) System.out.println("Книга '" + book.getTitle() + "' выдана читателю " + reader.getName());
        else System.out.println("Книги '" + book.getTitle() + "' нет в наличии.");
    }

    public void returnBook(String isbn) {
        Book book = books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
        if(book!=null){ book.returnCopy(); System.out.println("Книга '" + book.getTitle() + "' возвращена в библиотеку."); }
        else System.out.println("Книга с ISBN " + isbn + " не найдена в библиотеке.");
    }

    public void showBooks() { books.forEach(System.out::println); }
    public void showReaders() { readers.forEach(System.out::println); }
}

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Book b1 = new Book("Война и мир","Л.Н. Толстой","ISBN001",3);
        Book b2 = new Book("Преступление и наказание","Ф.М. Достоевский","ISBN002",2);
        Book b3 = new Book("Мастер и Маргарита","М. Булгаков","ISBN003",1);

        library.addBook(b1); library.addBook(b2); library.addBook(b3);

        Reader r1 = new Reader("Иван Иванов",1);
        Reader r2 = new Reader("Петр Петров",2);

        library.registerReader(r1); library.registerReader(r2);

        library.showBooks(); library.showReaders();

        library.issueBook("ISBN001",1);
        library.issueBook("ISBN003",2);
        library.issueBook("ISBN003",1);

        library.returnBook("ISBN003");
        library.issueBook("ISBN003",1);

        library.removeBook("ISBN002");
        library.removeReader(2);

        library.showBooks(); library.showReaders();
    }
}
