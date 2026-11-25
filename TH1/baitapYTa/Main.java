public class Main {
    public static void main(String[] args) {

        YTaTruong yt1 = new YTaTruong(
                "YT01", "Nguyen Van An", 35, 10);

        YTaNhi yt2 = new YTaNhi(
                "YT02", "Tran Thi Hoa", 28, 5);

        System.out.println("=== Y TA TRUONG ===");
        yt1.hienThiThongTin();
        System.out.println("So nam kinh nghiem: "
                + yt1.getSoNamKinhNghiem());
        yt1.chamSocBenhNhan();
        yt1.phanCongCongViec();

        System.out.println();

        System.out.println("=== Y TA NHI ===");
        yt2.hienThiThongTin();
        System.out.println("So benh nhi: "
                + yt2.getSoBenhNhi());
        yt2.chamSocBenhNhan();
        yt2.chamSocTreEm();
    }
}
