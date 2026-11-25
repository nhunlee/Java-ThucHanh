public class YTa {
    private String maYTa;
    private String hoTen;
    private int tuoi;

    public YTa(String maYTa, String hoTen, int tuoi) {
        this.maYTa = maYTa;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
    }

    public String getMaYTa() {
        return maYTa;
    }

    public void setMaYTa(String maYTa) {
        this.maYTa = maYTa;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public void hienThiThongTin() {
        System.out.println("Ma y ta: " + maYTa);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
    }

    public void chamSocBenhNhan() {
        System.out.println("Y ta dang cham soc benh nhan.");
    }

    private boolean hopLeTuoi(int tuoi) {
        return tuoi >= 18;
    }
}
