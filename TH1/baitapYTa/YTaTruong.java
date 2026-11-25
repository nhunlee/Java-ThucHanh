public class YTaTruong extends YTa {
    private int soNamKinhNghiem;

    public YTaTruong(String maYTa, String hoTen, int tuoi,
                     int soNamKinhNghiem) {
        super(maYTa, hoTen, tuoi);
        this.soNamKinhNghiem = soNamKinhNghiem;
    }

    public int getSoNamKinhNghiem() {
        return soNamKinhNghiem;
    }

    public void setSoNamKinhNghiem(int soNamKinhNghiem) {
        this.soNamKinhNghiem = soNamKinhNghiem;
    }

    public void phanCongCongViec() {
        System.out.println("Y ta truong dang phan cong cong viec.");
    }
}
