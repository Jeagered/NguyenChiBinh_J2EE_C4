import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class Buoi1 {

    static List<Book> listBook = new ArrayList<>();
    static Scanner x = new Scanner(System.in, "UTF-8");

    public static void main(String[] args) throws Exception {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        listBook.add(new Book(1, "Lap trinh Java nang cao", "Nguyen Thanh Nam", 180000));
        listBook.add(new Book(2, "Lap trinh C co ban", "Tran Minh Tuan", 120000));
        listBook.add(new Book(3, "Cau truc du lieu va giai thuat", "Le Hoang Anh", 200000));
        listBook.add(new Book(4, "Lap trinh Python co ban", "Pham Quoc Bao", 150000));
        listBook.add(new Book(5, "Co so du lieu", "Hoang Thi Mai", 170000));
        listBook.add(new Book(6, "Lap trinh huong doi tuong Java", "Nguyen Van Hung", 190000));
        listBook.add(new Book(7, "Thiet ke he thong thong tin", "Tran Thi Lan", 210000));
        listBook.add(new Book(8, "Phan tich va thiet ke thuat toan", "Le Minh Khoa", 230000));
        listBook.add(new Book(9, "Lap trinh Web voi Spring Boot", "Pham Duc Long", 250000));
        listBook.add(new Book(10, "An toan va bao mat thong tin", "Do Quang Huy", 220000));

        String menu = """
                ========== MENU QUAN LY SACH ==========
                1. Them 1 cuon sach
                2. Xoa 1 cuon sach
                3. Thay doi cuon sach
                4. Xuat thong tin tat ca cac cuon sach
                5. Tim cuon sach co tua de chua chu "Lap trinh"
                6. Lay sach: Nhap K va gia P, lay toi da K sach co gia <= P
                7. Nhap danh sach tac gia, in ra sach cua ho
                0. Thoat
                =======================================
                """;

        int chon;
        do {
            System.out.println(menu);
            System.out.print("Chon chuc nang: ");
            chon = x.nextInt();
            x.nextLine();

            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                    System.out.println("Them sach thanh cong!");
                }

                case 2 -> {
                    System.out.print("Nhap ma sach can xoa: ");
                    int id = x.nextInt();
                    boolean removed = listBook.removeIf(u -> u.getId() == id);
                    System.out.println(removed ? "Da xoa!" : "Khong tim thay sach!");
                }

                case 3 -> {
                    System.out.print("Nhap ma sach can sua: ");
                    int id = x.nextInt();
                    x.nextLine();

                    Optional<Book> opt = listBook.stream()
                            .filter(u -> u.getId() == id)
                            .findFirst();

                    if (opt.isPresent()) {
                        Book u = opt.get();
                        System.out.print("Nhap ten sach: ");
                        u.setTitle(x.nextLine());
                        System.out.print("Nhap tac gia: ");
                        u.setAuthor(x.nextLine());
                        System.out.print("Nhap don gia: ");
                        u.setPrice(x.nextDouble());
                        System.out.println("Cap nhat thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sach!");
                    }
                }

                case 4 -> {
                    System.out.println("\n========== DANH SACH SACH ==========");
                    listBook.forEach(Book::output);
                }

                case 5 -> {
                    System.out.println("\n========== SACH CHUA 'LAP TRINH' ==========");
                    listBook.stream()
                            .filter(u -> u.getTitle().toLowerCase().contains("lap trinh"))
                            .forEach(Book::output);
                }

                case 6 -> {
                    System.out.print("Nhap K: ");
                    int K = x.nextInt();
                    System.out.print("Nhap P: ");
                    double P = x.nextDouble();

                    listBook.stream()
                            .filter(u -> u.getPrice() <= P)
                            .limit(K)
                            .forEach(Book::output);
                }

                case 7 -> {
                    System.out.print("Nhap so tac gia: ");
                    int n = x.nextInt();
                    x.nextLine();

                    Set<String> tacGia = new HashSet<>();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhap tac gia " + (i + 1) + ": ");
                        tacGia.add(x.nextLine().toLowerCase());
                    }

                    listBook.stream()
                            .filter(u -> tacGia.contains(u.getAuthor().toLowerCase()))
                            .forEach(Book::output);
                }

                case 0 -> System.out.println("Thoat chuong trinh!");

                default -> System.out.println("Chuc nang khong hop le!");
            }

        } while (chon != 0);
    }
}
