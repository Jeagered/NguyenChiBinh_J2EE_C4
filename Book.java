
import java.util.Scanner;

/**
 * Class Book để lưu trữ thông tin sách
 * 
 * @author ADMI
 */
public class Book {
    private int id;
    private String title;
    private String author;
    private double price;

    // Constructor
    public Book() {
    }

    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    // Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Phương thức nhập thông tin 1 cuốn sách
    public void input() {
        Scanner x = new Scanner(System.in);
        System.out.print("Nhập mã sách: ");
        this.id = Integer.parseInt(x.nextLine());
        System.out.print("Nhập tên sách: ");
        this.title = x.nextLine();
        System.out.print("Nhập tác giả: ");
        this.author = x.nextLine();
        System.out.print("Nhập đơn giá: ");
        this.price = x.nextLong();
    }

    // Phương thức xuất thông tin 1 cuốn sách
    public void output() {
        System.out.println("BOOK: " + id + ", Mo Ta:  " + title + ", Tac Gia: " + author + ", Gia: " + price);
    }
}
