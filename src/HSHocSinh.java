public class HSHocSinh {
    private Nguoi nguoi_141;
    private String lop_141;
    private String khoaHoc_141;
    private String kyHoc_141;

    public HSHocSinh(Nguoi nguoi_141, String lop_141, String khoaHoc_141, String kyHoc_141) {
        this.nguoi_141 = nguoi_141;
        this.lop_141 = lop_141;
        this.khoaHoc_141 = khoaHoc_141;
        this.kyHoc_141 = kyHoc_141;
    }

    public String getLop_141() { return lop_141; }
    public String getNgaySinh_141() { return nguoi_141.getNgaySinh_141(); }
    public String getQueQuan_141() { return nguoi_141.getQueQuan_141(); }

    public void hienThiThongTin_141() {
        nguoi_141.hienThiThongTin_141();
        System.out.printf("Lớp: %s, Khóa học: %s, Kỳ học: %s%n", lop_141, khoaHoc_141, kyHoc_141);
    }
}

