package quan_ly_tv;

import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean isAvailable;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " - " + author + " - " + (isAvailable ? "Available" : "Borrowed");
    }
}

class User {
    int id;
    String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
        System.out.println("==> Thêm sách thành công!");
    }

    public void showBooks() {
        if (books.isEmpty()) {
            System.out.println("Chưa có sách trong thư viện.");
            return;
        }
        System.out.println("Danh sách sách:");
        for (Book b : books) System.out.println(b);
    }

    public void findBook(String name) {
        boolean found = false;
        for (Book b : books) {
            if (b.title.toLowerCase().contains(name.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy sách có tên: " + name);
    }

    public void borrowBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                if (b.isAvailable) {
                    b.isAvailable = false;
                    System.out.println("==> Mượn sách thành công!");
                } else {
                    System.out.println("Sách đã được mượn!");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy sách có ID này!");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                if (!b.isAvailable) {
                    b.isAvailable = true;
                    System.out.println("==> Trả sách thành công!");
                } else {
                    System.out.println("Sách này chưa được mượn!");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy sách có ID này!");
    }
}

public class QuanLyThuVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        int chon;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Xem danh sách sách");
            System.out.println("3. Tìm sách theo tên");
            System.out.println("4. Mượn sách");
            System.out.println("5. Trả sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1 -> {
                    System.out.print("Nhập ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nhập tên sách: ");
                    String title = sc.nextLine();
                    System.out.print("Tác giả: ");
                    String author = sc.nextLine();
                    lib.addBook(new Book(id, title, author));
                }
                case 2 -> lib.showBooks();
                case 3 -> {
                    System.out.print("Nhập tên sách cần tìm: ");
                    String name = sc.nextLine();
                    lib.findBook(name);
                }
                case 4 -> {
                    System.out.print("Nhập ID sách cần mượn: ");
                    int id = sc.nextInt();
                    lib.borrowBook(id);
                }
                case 5 -> {
                    System.out.print("Nhập ID sách cần trả: ");
                    int id = sc.nextInt();
                    lib.returnBook(id);
                }
                case 0 -> System.out.println("Thoát chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);

        sc.close();
    }
}
