public class Nguoi {
    private String hoTen_141;
    private String ngaySinh_141;
    private String queQuan_141;

    public Nguoi(String hoTen_141, String ngaySinh_141, String queQuan_141) {
        this.hoTen_141 = hoTen_141;
        this.ngaySinh_141 = ngaySinh_141;
        this.queQuan_141 = queQuan_141;
    }

    public String getHoTen_141() { return hoTen_141; }
    public String getNgaySinh_141() { return ngaySinh_141; }
    public String getQueQuan_141() { return queQuan_141; }

    public void hienThiThongTin_141() {
        System.out.printf("Họ tên: %s, Ngày sinh: %s, Quê quán: %s%n",
                hoTen_141, ngaySinh_141, queQuan_141);
    }
}
