package quan_ly_sv;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyDiemSinhVien {
    static class SinhVien {
        String ten;
        double diem;

        SinhVien(String ten, double diem) {
            this.ten = ten;
            this.diem = diem;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SinhVien> ds = new ArrayList<>();
        int chon;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. In danh sách");
            System.out.println("3. Tính điểm trung bình");
            System.out.println("4. Tìm sinh viên điểm cao nhất");
            System.out.println("5. Tìm sinh viên điểm thấp nhất");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1 -> {
                    System.out.print("Nhập số sinh viên: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < n; i++) {
                        System.out.printf("SV %d: Tên = ", i + 1);
                        String ten = sc.nextLine();
                        System.out.print("Điểm = ");
                        double diem = sc.nextDouble();
                        sc.nextLine();
                        ds.add(new SinhVien(ten, diem));
                    }
                }
                case 2 -> {
                    System.out.println("Danh sách sinh viên:");
                    for (SinhVien sv : ds) {
                        System.out.printf("Tên: %s, Điểm: %.2f\n", sv.ten, sv.diem);
                    }
                }
                case 3 -> {
                    if (ds.isEmpty()) {
                        System.out.println("Danh sách rỗng!");
                        break;
                    }
                    double tong = 0;
                    for (SinhVien sv : ds) tong += sv.diem;
                    System.out.printf("Điểm trung bình cả lớp: %.2f\n", tong / ds.size());
                }
                case 4 -> {
                    if (ds.isEmpty()) {
                        System.out.println("Danh sách rỗng!");
                        break;
                    }
                    SinhVien max = ds.get(0);
                    for (SinhVien sv : ds)
                        if (sv.diem > max.diem) max = sv;
                    System.out.printf("SV điểm cao nhất: %s (%.2f)\n", max.ten, max.diem);
                }
                case 5 -> {
                    if (ds.isEmpty()) {
                        System.out.println("Danh sách rỗng!");
                        break;
                    }
                    SinhVien min = ds.get(0);
                    for (SinhVien sv : ds)
                        if (sv.diem < min.diem) min = sv;
                    System.out.printf("SV điểm thấp nhất: %s (%.2f)\n", min.ten, min.diem);
                }
                case 0 -> System.out.println("Thoát chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
        sc.close();
    }
}
