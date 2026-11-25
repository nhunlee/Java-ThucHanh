public class YTaNhi extends YTa {
    private int soBenhNhi;

    public YTaNhi(String maYTa, String hoTen, int tuoi,
                  int soBenhNhi) {
        super(maYTa, hoTen, tuoi);
        this.soBenhNhi = soBenhNhi;
    }

    public int getSoBenhNhi() {
        return soBenhNhi;
    }

    public void setSoBenhNhi(int soBenhNhi) {
        this.soBenhNhi = soBenhNhi;
    }

    public void chamSocTreEm() {
        System.out.println("Y ta nhi dang cham soc tre em.");
    }
}
