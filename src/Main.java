import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc_141 = new Scanner(System.in);
        QuanLyHocSinh qlhs_141 = new QuanLyHocSinh();

        while (true) {
            System.out.println("\n===== MENU HỌC SINH =====");
            System.out.println("1. Nhập danh sách học sinh");
            System.out.println("2. Hiển thị tất cả học sinh");
            System.out.println("3. Hiển thị học sinh sinh năm 1985 và quê Thái Nguyên");
            System.out.println("4. Hiển thị học sinh lớp 10A1");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_141 = sc_141.nextInt();
            sc_141.nextLine();

            switch (chon_141) {
                case 1 -> qlhs_141.nhapHocSinh_141(sc_141);
                case 2 -> qlhs_141.hienThiTatCa_141();
                case 3 -> qlhs_141.hienThi1985ThaiNguyen_141();
                case 4 -> qlhs_141.hienThiLop10A1_141();
                case 5 -> {
                    System.out.println("Thoát chương trình.");
                    sc_141.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}
