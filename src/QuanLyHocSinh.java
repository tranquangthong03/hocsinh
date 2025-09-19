import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyHocSinh {
    private ArrayList<HSHocSinh> danhSach_141 = new ArrayList<>();

    // Nhập danh sách học sinh
    public void nhapHocSinh_141(Scanner sc_141) {
        System.out.print("Nhập số học sinh: ");
        int n_141 = sc_141.nextInt();
        sc_141.nextLine();

        for (int i_141 = 0; i_141 < n_141; i_141++) {
            System.out.println("\nNhập thông tin học sinh thứ " + (i_141 + 1));
            System.out.print("Họ tên: ");
            String hoTen_141 = sc_141.nextLine();
            System.out.print("Ngày sinh (yyyy hoặc dd/MM/yyyy): ");
            String ngaySinh_141 = sc_141.nextLine();
            System.out.print("Quê quán: ");
            String queQuan_141 = sc_141.nextLine();

            System.out.print("Lớp: ");
            String lop_141 = sc_141.nextLine();
            System.out.print("Khóa học: ");
            String khoaHoc_141 = sc_141.nextLine();
            System.out.print("Kỳ học: ");
            String kyHoc_141 = sc_141.nextLine();

            Nguoi nguoi_141 = new Nguoi(hoTen_141, ngaySinh_141, queQuan_141);
            danhSach_141.add(new HSHocSinh(nguoi_141, lop_141, khoaHoc_141, kyHoc_141));
        }
    }

    // Hiển thị tất cả học sinh
    public void hienThiTatCa_141() {
        for (HSHocSinh hs_141 : danhSach_141) {
            hs_141.hienThiThongTin_141();
            System.out.println("-----------------");
        }
    }

    // Hiển thị học sinh sinh năm 1985 và quê Thái Nguyên
    public void hienThi1985ThaiNguyen_141() {
        for (HSHocSinh hs_141 : danhSach_141) {
            if (hs_141.getNgaySinh_141().contains("1985") &&
                    hs_141.getQueQuan_141().equalsIgnoreCase("Thái Nguyên")) {
                hs_141.hienThiThongTin_141();
                System.out.println("-----------------");
            }
        }
    }

    // Hiển thị học sinh lớp 10A1
    public void hienThiLop10A1_141() {
        for (HSHocSinh hs_141 : danhSach_141) {
            if (hs_141.getLop_141().equalsIgnoreCase("10A1")) {
                hs_141.hienThiThongTin_141();
                System.out.println("-----------------");
            }
        }
    }
}

